// default package

import android.content.Intent;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ an7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                cn7 cn7Var = (cn7) this.c;
                TLRPC.User user = (TLRPC.User) this.b;
                cn7Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.P2(user.id));
                    break;
                }
                break;
            case 1:
                ((s45) this.c).a((TLRPC.User) this.b);
                break;
            case 2:
                zn7 zn7Var = (zn7) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList = zn7Var.c;
                wn7[] wn7VarArr = zn7Var.b;
                HashSet hashSet = zn7Var.e;
                HashSet hashSet2 = zn7Var.d;
                if (!zn7Var.h) {
                    zn7Var.n = false;
                    if (tLObject instanceof TL_feed.TL_interestCategories) {
                        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                        arrayList.clear();
                        arrayList.addAll(tL_interestCategories.categories);
                        if (!zn7Var.f && hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(tL_interestCategories.selected);
                            hashSet.clear();
                            hashSet.addAll(tL_interestCategories.selected);
                        }
                        zn7Var.Q0(false);
                        zn7.P0(wn7VarArr[0]);
                        break;
                    } else {
                        zn7Var.r = true;
                        zn7.P0(wn7VarArr[0]);
                        break;
                    }
                }
                break;
            case 3:
                ((go7) this.c).a.presentFragment(cv1.ga(((TLRPC.User) this.b).id));
                break;
            case 4:
                ((go7) this.c).a.presentFragment(ProfileActivity.P2(((TLRPC.User[]) this.b)[0].id));
                break;
            case 5:
                n01.r(((go7) this.c).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.b).url), true, false);
                break;
            case 6:
                ((l55) this.c).a((TLRPC.User) this.b);
                break;
            case 7:
                Intent intent = (Intent) this.c;
                Intent intent2 = (Intent) this.b;
                a.b.sendBroadcast(intent);
                a.b.sendBroadcast(intent2);
                break;
            case 8:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.c).a, "setAppBadgeCount", (String) null, (Bundle) this.b);
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 9:
                Uri uri = (Uri) this.c;
                File file = (File) this.b;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        break;
                    } catch (Exception e3) {
                        yc4.g(e3, true);
                        return;
                    }
                }
                break;
            case 10:
                dr7 dr7Var = (dr7) this.c;
                if (dr7Var.s.remove((String) this.b)) {
                    dr7Var.Z(true);
                    break;
                }
                break;
            case 11:
                ((zr8) this.c).x((HashSet) this.b);
                break;
            case 12:
                dr7 dr7Var2 = (dr7) this.c;
                ej6 ej6Var = (ej6) this.b;
                ArrayList arrayList2 = dr7Var2.b;
                ArrayList arrayList3 = dr7Var2.a;
                int m = ej6Var.m();
                boolean z = false;
                for (int i3 = 0; i3 < m; i3++) {
                    ej6Var.j(i3);
                    ArrayList arrayList4 = (ArrayList) ej6Var.n(i3);
                    int size = arrayList4.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        y57 y57Var = (y57) arrayList4.get(i4);
                        boolean z2 = y57Var.J;
                        TLRPC.Message message = y57Var.k;
                        if (z2) {
                            j = y57.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            j = j2 != 0 ? -j2 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) dr7Var2.c.f(j);
                        if (sparseArray != null) {
                            y57 y57Var2 = (y57) sparseArray.get(y57Var.e1());
                            if (y57Var2 != null && (y57Var2.I || y57Var2.J)) {
                                y57Var2 = null;
                            }
                            if (y57Var2 != null) {
                                sparseArray.put(y57Var.e1(), y57Var);
                                int indexOf = arrayList3.indexOf(y57Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, y57Var);
                                }
                                int indexOf2 = arrayList2.indexOf(y57Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, y57Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    dr7Var2.Z(false);
                    break;
                }
                break;
            case 13:
                ((NotificationsCustomSettingsActivity) this.c).l0((ArrayList) this.b);
                break;
            case 14:
                nx0[] nx0VarArr = (nx0[]) this.c;
                boolean[] zArr = (boolean[]) this.b;
                nx0VarArr[0] = null;
                ps7.a = null;
                zArr[0] = true;
                break;
            case 15:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                String str = (String) this.b;
                e S2 = LaunchActivity.S();
                e31 b0 = S2 != null ? e31.b0(S2) : e31.Y();
                TLRPC.Document document = starGift.getDocument();
                w21 q = document != null ? b0.q(document, str) : b0.Q(R.raw.contact_check, 36, str);
                q.u = true;
                q.j();
                break;
            case 16:
                ((rv7) this.c).X(((tac) this.b).d);
                break;
            case 17:
                az7 az7Var = (az7) this.c;
                View view = (View) this.b;
                if (view instanceof q44) {
                    q44 q44Var = (q44) view;
                    q44Var.m();
                    az7Var.C0(q44Var, true);
                    break;
                }
                break;
            case 18:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.c;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.b;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, sc6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 19:
                kz7 kz7Var = (kz7) this.c;
                sc9 sc9Var = (sc9) this.b;
                kz7Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) kz7Var.h(kz7Var.f(), true, false, false).c;
                RectF f = kz7Var.f();
                Object obj = kz7Var.a.b;
                kz7Var.w = new qx(byteBuffer, 0, f);
                kz7Var.a(false);
                sc9Var.run();
                break;
            case 20:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.c;
                Runnable runnable = (Runnable) this.b;
                for (xk2 xk2Var : passcodeActivity.n.f) {
                    xk2Var.D(0.0f);
                }
                runnable.run();
                break;
            case 21:
                n08 n08Var = (n08) this.c;
                a8 a8Var = (a8) this.b;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) n08Var.c;
                a8Var.setText(sc6.M0(!passcodeActivity2.E ? 2131747372 : 2131747373, null));
                a8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.w0();
                if (passcodeActivity2.o0()) {
                    passcodeActivity2.h.setInputType(524417);
                    gl.U3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 22:
                ((PasskeysActivity) this.c).X((TL_account.Passkey) this.b);
                break;
            case 23:
                ((zec) this.c).a(null, ((Throwable) this.b).getMessage());
                break;
            case 24:
                z28 z28Var = (z28) this.c;
                oj7 oj7Var = (oj7) this.b;
                int[] iArr = z28Var.y;
                byte b = oj7Var.a;
                if (b == 2) {
                    if (!(z28Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = z28Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) z28Var.H.get(i5);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    z28Var.G = tL_secureRequiredType;
                                    z28Var.S1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(z28Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = z28Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) z28Var.H.get(i6);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    z28Var.G = tL_secureRequiredType2;
                                    z28Var.S1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(z28Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = z28Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) z28Var.H.get(i7);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    z28Var.G = tL_secureRequiredType3;
                                    z28Var.S1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(z28Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = z28Var.H.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) z28Var.H.get(i8);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                z28Var.G = tL_secureRequiredType4;
                                z28Var.S1();
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(oj7Var.b)) {
                    z28Var.Z[0].setText(oj7Var.b);
                }
                if (!TextUtils.isEmpty(oj7Var.d)) {
                    z28Var.Z[1].setText(oj7Var.d);
                }
                if (!TextUtils.isEmpty(oj7Var.c)) {
                    z28Var.Z[2].setText(oj7Var.c);
                }
                if (!TextUtils.isEmpty(oj7Var.e)) {
                    z28Var.Z[7].setText(oj7Var.e);
                }
                int i9 = oj7Var.n;
                if (i9 != 0) {
                    if (i9 == 1) {
                        z28Var.x = "male";
                        z28Var.Z[4].setText(sc6.M0(2131747227, null));
                    } else if (i9 == 2) {
                        z28Var.x = "female";
                        z28Var.Z[4].setText(sc6.M0(2131747288, null));
                    }
                }
                if (!TextUtils.isEmpty(oj7Var.m)) {
                    String str2 = oj7Var.m;
                    z28Var.s = str2;
                    String str3 = (String) z28Var.Z0.get(str2);
                    if (str3 != null) {
                        z28Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(oj7Var.l)) {
                    String str4 = oj7Var.l;
                    z28Var.w = str4;
                    String str5 = (String) z28Var.Z0.get(str4);
                    if (str5 != null) {
                        z28Var.Z[6].setText(str5);
                    }
                }
                int i10 = oj7Var.k;
                if (i10 > 0 && oj7Var.j > 0 && oj7Var.i > 0) {
                    z28Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(oj7Var.j), Integer.valueOf(oj7Var.i)));
                }
                int i11 = oj7Var.h;
                if (i11 <= 0 || (i = oj7Var.g) <= 0 || (i2 = oj7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    z28Var.Z[8].setText(sc6.M0(2131747213, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i11;
                    z28Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(oj7Var.g), Integer.valueOf(oj7Var.f)));
                    break;
                }
                break;
            case 25:
                z28 z28Var2 = (z28) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    z28Var2.K = password;
                    if (TwoStepVerificationActivity.Z(password, false)) {
                        TwoStepVerificationActivity.d0(z28Var2.K);
                        z28Var2.U1();
                        if (z28Var2.a0[0].getVisibility() == 0) {
                            z28Var2.Z[0].requestFocus();
                            gl.F3(z28Var2.Z[0]);
                        }
                        if (z28Var2.O0 == 1) {
                            z28Var2.D1(true);
                            break;
                        }
                    } else {
                        ij.u0(z28Var2.getParentActivity(), sc6.M0(2131743467, null), true);
                        break;
                    }
                }
                break;
            case 26:
                z28 z28Var3 = (z28) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                if (tL_error == null) {
                    z28Var3.g1 = true;
                    z28Var3.M0(true);
                    z28Var3.finishFragment();
                    break;
                } else {
                    z28Var3.P1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ij.u0(z28Var3.getParentActivity(), sc6.M0(2131743467, null), true);
                        break;
                    } else {
                        z28Var3.O1(sc6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 27:
                ((u28) this.c).a.L = ((TLRPC.TL_error) this.b).text;
                break;
            case 28:
                p pVar = (p) this.c;
                View view2 = (View) this.b;
                pVar.I0(false);
                view2.callOnClick();
                break;
            default:
                p pVar2 = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                pVar2.M0(true, false);
                if (tL_error2 == null) {
                    if (pVar2.getParentActivity() != null) {
                        v38 v38Var = pVar2.e0;
                        if (v38Var != null) {
                            gl.r(v38Var);
                            pVar2.e0 = null;
                        }
                        pVar2.g0();
                        break;
                    }
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    uu3 uu3Var = pVar2.T;
                    try {
                        uu3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    gl.B3(2.5f, uu3Var, null);
                    uu3 uu3Var2 = pVar2.T;
                    uu3Var2.a.setText("");
                    uu3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    pVar2.K0(sc6.M0(R.string.AppName, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    pVar2.K0(sc6.M0(R.string.AppName, null), tL_error2.text);
                    break;
                }
                break;
        }
    }
}
