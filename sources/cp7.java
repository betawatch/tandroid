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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cp7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                ep7 ep7Var = (ep7) this.b;
                String str = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str));
                intent.putExtra("sms_body", ue6.a0(null, null, 2131748862, "https://telegram.org/dl"));
                ep7Var.getContext().startActivity(intent);
                break;
            case 1:
                ep7 ep7Var2 = (ep7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                ep7Var2.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(user.id));
                    break;
                }
                break;
            case 2:
                ((z55) this.b).a((TLRPC.User) this.c);
                break;
            case 3:
                hq7 hq7Var = (hq7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = hq7Var.c;
                eq7[] eq7VarArr = hq7Var.b;
                HashSet hashSet = hq7Var.e;
                HashSet hashSet2 = hq7Var.d;
                if (!hq7Var.h) {
                    hq7Var.n = false;
                    if (tLObject instanceof TL_feed.TL_interestCategories) {
                        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                        arrayList.clear();
                        arrayList.addAll(tL_interestCategories.categories);
                        if (!hq7Var.f && hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(tL_interestCategories.selected);
                            hashSet.clear();
                            hashSet.addAll(tL_interestCategories.selected);
                        }
                        hq7Var.q1(false);
                        hq7.p1(eq7VarArr[0]);
                        break;
                    } else {
                        hq7Var.r = true;
                        hq7.p1(eq7VarArr[0]);
                        break;
                    }
                }
                break;
            case 4:
                ((qq7) this.b).a.presentFragment(ov1.ga(((TLRPC.User) this.c).id));
                break;
            case 5:
                ((qq7) this.b).a.presentFragment(ProfileActivity.Q2(((TLRPC.User[]) this.c)[0].id));
                break;
            case 6:
                y01.r(((qq7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                break;
            case 7:
                ((l75) this.b).a((TLRPC.User) this.c);
                break;
            case 8:
                Intent intent2 = (Intent) this.b;
                Intent intent3 = (Intent) this.c;
                a.b.sendBroadcast(intent2);
                a.b.sendBroadcast(intent3);
                break;
            case 9:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 10:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        break;
                    } catch (Exception e3) {
                        zd4.g(e3, true);
                        return;
                    }
                }
                break;
            case 11:
                pt7 pt7Var = (pt7) this.b;
                if (pt7Var.s.remove((String) this.c)) {
                    pt7Var.Z(true);
                    break;
                }
                break;
            case 12:
                ((mu8) this.b).x((HashSet) this.c);
                break;
            case 13:
                pt7 pt7Var2 = (pt7) this.b;
                fl6 fl6Var = (fl6) this.c;
                ArrayList arrayList2 = pt7Var2.b;
                ArrayList arrayList3 = pt7Var2.a;
                int m = fl6Var.m();
                boolean z = false;
                for (int i3 = 0; i3 < m; i3++) {
                    fl6Var.j(i3);
                    ArrayList arrayList4 = (ArrayList) fl6Var.n(i3);
                    int size = arrayList4.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        z77 z77Var = (z77) arrayList4.get(i4);
                        boolean z2 = z77Var.J;
                        TLRPC.Message message = z77Var.k;
                        if (z2) {
                            j = z77.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            j = j2 != 0 ? -j2 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) pt7Var2.c.f(j);
                        if (sparseArray != null) {
                            z77 z77Var2 = (z77) sparseArray.get(z77Var.e1());
                            if (z77Var2 != null && (z77Var2.I || z77Var2.J)) {
                                z77Var2 = null;
                            }
                            if (z77Var2 != null) {
                                sparseArray.put(z77Var.e1(), z77Var);
                                int indexOf = arrayList3.indexOf(z77Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, z77Var);
                                }
                                int indexOf2 = arrayList2.indexOf(z77Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, z77Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    pt7Var2.Z(false);
                    break;
                }
                break;
            case 14:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                break;
            case 15:
                yx0[] yx0VarArr = (yx0[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                yx0VarArr[0] = null;
                cv7.a = null;
                zArr[0] = true;
                break;
            case 16:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str2 = (String) this.c;
                e S2 = LaunchActivity.S();
                p31 b0 = S2 != null ? p31.b0(S2) : p31.Y();
                TLRPC.Document document = starGift.getDocument();
                h31 q = document != null ? b0.q(document, str2) : b0.Q(R.raw.contact_check, 36, str2);
                q.u = true;
                q.j();
                break;
            case 17:
                ((dy7) this.b).Z(((hdc) this.c).d);
                break;
            case 18:
                m18 m18Var = (m18) this.b;
                View view = (View) this.c;
                if (view instanceof o54) {
                    o54 o54Var = (o54) view;
                    o54Var.m();
                    m18Var.C0(o54Var, true);
                    break;
                }
                break;
            case 19:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, ue6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 20:
                w18 w18Var = (w18) this.b;
                ef9 ef9Var = (ef9) this.c;
                w18Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) w18Var.h(w18Var.f(), true, false, false).c;
                RectF f = w18Var.f();
                Object obj = w18Var.a.b;
                w18Var.w = new px(byteBuffer, 0, f);
                w18Var.a(false);
                ef9Var.run();
                break;
            case 21:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                for (rl2 rl2Var : passcodeActivity.n.f) {
                    rl2Var.D(0.0f);
                }
                runnable.run();
                break;
            case 22:
                y28 y28Var = (y28) this.b;
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) y28Var.c;
                a8Var.setText(ue6.M0(!passcodeActivity2.E ? 2131747370 : 2131747371, null));
                a8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.x0();
                if (passcodeActivity2.q0()) {
                    passcodeActivity2.h.setInputType(524417);
                    gl.U3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 23:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                break;
            case 24:
                ((ohc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 25:
                l58 l58Var = (l58) this.b;
                rl7 rl7Var = (rl7) this.c;
                int[] iArr = l58Var.y;
                byte b = rl7Var.a;
                if (b == 2) {
                    if (!(l58Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = l58Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) l58Var.H.get(i5);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    l58Var.G = tL_secureRequiredType;
                                    l58Var.T1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(l58Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = l58Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) l58Var.H.get(i6);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    l58Var.G = tL_secureRequiredType2;
                                    l58Var.T1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(l58Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = l58Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) l58Var.H.get(i7);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    l58Var.G = tL_secureRequiredType3;
                                    l58Var.T1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(l58Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = l58Var.H.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) l58Var.H.get(i8);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                l58Var.G = tL_secureRequiredType4;
                                l58Var.T1();
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.b)) {
                    l58Var.Z[0].setText(rl7Var.b);
                }
                if (!TextUtils.isEmpty(rl7Var.d)) {
                    l58Var.Z[1].setText(rl7Var.d);
                }
                if (!TextUtils.isEmpty(rl7Var.c)) {
                    l58Var.Z[2].setText(rl7Var.c);
                }
                if (!TextUtils.isEmpty(rl7Var.e)) {
                    l58Var.Z[7].setText(rl7Var.e);
                }
                int i9 = rl7Var.n;
                if (i9 != 0) {
                    if (i9 == 1) {
                        l58Var.x = "male";
                        l58Var.Z[4].setText(ue6.M0(2131747225, null));
                    } else if (i9 == 2) {
                        l58Var.x = "female";
                        l58Var.Z[4].setText(ue6.M0(2131747286, null));
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.m)) {
                    String str3 = rl7Var.m;
                    l58Var.s = str3;
                    String str4 = (String) l58Var.Z0.get(str3);
                    if (str4 != null) {
                        l58Var.Z[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.l)) {
                    String str5 = rl7Var.l;
                    l58Var.w = str5;
                    String str6 = (String) l58Var.Z0.get(str5);
                    if (str6 != null) {
                        l58Var.Z[6].setText(str6);
                    }
                }
                int i10 = rl7Var.k;
                if (i10 > 0 && rl7Var.j > 0 && rl7Var.i > 0) {
                    l58Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(rl7Var.j), Integer.valueOf(rl7Var.i)));
                }
                int i11 = rl7Var.h;
                if (i11 <= 0 || (i = rl7Var.g) <= 0 || (i2 = rl7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    l58Var.Z[8].setText(ue6.M0(2131747211, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i11;
                    l58Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(rl7Var.g), Integer.valueOf(rl7Var.f)));
                    break;
                }
                break;
            case 26:
                l58 l58Var2 = (l58) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    l58Var2.K = password;
                    if (TwoStepVerificationActivity.b0(password, false)) {
                        TwoStepVerificationActivity.f0(l58Var2.K);
                        l58Var2.V1();
                        if (l58Var2.a0[0].getVisibility() == 0) {
                            l58Var2.Z[0].requestFocus();
                            gl.F3(l58Var2.Z[0]);
                        }
                        if (l58Var2.O0 == 1) {
                            l58Var2.E1(true);
                            break;
                        }
                    } else {
                        ij.u0(l58Var2.getParentActivity(), ue6.M0(2131743465, null), true);
                        break;
                    }
                }
                break;
            case 27:
                l58 l58Var3 = (l58) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    l58Var3.g1 = true;
                    l58Var3.N0(true);
                    l58Var3.finishFragment();
                    break;
                } else {
                    l58Var3.Q1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ij.u0(l58Var3.getParentActivity(), ue6.M0(2131743465, null), true);
                        break;
                    } else {
                        l58Var3.P1(ue6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 28:
                ((g58) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                break;
            default:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.J0(false);
                view2.callOnClick();
                break;
        }
    }
}
