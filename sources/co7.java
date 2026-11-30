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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ co7(Object obj, Object obj2, byte b) {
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
                eo7 eo7Var = (eo7) this.b;
                String str = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str));
                intent.putExtra("sms_body", xd6.a0(null, null, 2131748862, "https://telegram.org/dl"));
                eo7Var.getContext().startActivity(intent);
                break;
            case 1:
                eo7 eo7Var2 = (eo7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                eo7Var2.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.P2(user.id));
                    break;
                }
                break;
            case 2:
                ((c55) this.b).a((TLRPC.User) this.c);
                break;
            case 3:
                ep7 ep7Var = (ep7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = ep7Var.c;
                bp7[] bp7VarArr = ep7Var.b;
                HashSet hashSet = ep7Var.e;
                HashSet hashSet2 = ep7Var.d;
                if (!ep7Var.h) {
                    ep7Var.n = false;
                    if (tLObject instanceof TL_feed.TL_interestCategories) {
                        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                        arrayList.clear();
                        arrayList.addAll(tL_interestCategories.categories);
                        if (!ep7Var.f && hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(tL_interestCategories.selected);
                            hashSet.clear();
                            hashSet.addAll(tL_interestCategories.selected);
                        }
                        ep7Var.b1(false);
                        ep7.a1(bp7VarArr[0]);
                        break;
                    } else {
                        ep7Var.r = true;
                        ep7.a1(bp7VarArr[0]);
                        break;
                    }
                }
                break;
            case 4:
                ((np7) this.b).a.presentFragment(cv1.fa(((TLRPC.User) this.c).id));
                break;
            case 5:
                ((np7) this.b).a.presentFragment(ProfileActivity.P2(((TLRPC.User[]) this.c)[0].id));
                break;
            case 6:
                n01.r(((np7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                break;
            case 7:
                ((o65) this.b).a((TLRPC.User) this.c);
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
                    ed4.g(e, true);
                    return;
                }
            case 10:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        break;
                    } catch (Exception e3) {
                        ed4.g(e3, true);
                        return;
                    }
                }
                break;
            case 11:
                ls7 ls7Var = (ls7) this.b;
                if (ls7Var.s.remove((String) this.c)) {
                    ls7Var.Z(true);
                    break;
                }
                break;
            case 12:
                ((it8) this.b).x((HashSet) this.c);
                break;
            case 13:
                ls7 ls7Var2 = (ls7) this.b;
                ik6 ik6Var = (ik6) this.c;
                ArrayList arrayList2 = ls7Var2.b;
                ArrayList arrayList3 = ls7Var2.a;
                int m = ik6Var.m();
                boolean z = false;
                for (int i3 = 0; i3 < m; i3++) {
                    ik6Var.j(i3);
                    ArrayList arrayList4 = (ArrayList) ik6Var.n(i3);
                    int size = arrayList4.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        a77 a77Var = (a77) arrayList4.get(i4);
                        boolean z2 = a77Var.J;
                        TLRPC.Message message = a77Var.k;
                        if (z2) {
                            j = a77.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            j = j2 != 0 ? -j2 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) ls7Var2.c.f(j);
                        if (sparseArray != null) {
                            a77 a77Var2 = (a77) sparseArray.get(a77Var.e1());
                            if (a77Var2 != null && (a77Var2.I || a77Var2.J)) {
                                a77Var2 = null;
                            }
                            if (a77Var2 != null) {
                                sparseArray.put(a77Var.e1(), a77Var);
                                int indexOf = arrayList3.indexOf(a77Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, a77Var);
                                }
                                int indexOf2 = arrayList2.indexOf(a77Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, a77Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    ls7Var2.Z(false);
                    break;
                }
                break;
            case 14:
                ((NotificationsCustomSettingsActivity) this.b).m0((ArrayList) this.c);
                break;
            case 15:
                nx0[] nx0VarArr = (nx0[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                nx0VarArr[0] = null;
                xt7.a = null;
                zArr[0] = true;
                break;
            case 16:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str2 = (String) this.c;
                e S2 = LaunchActivity.S();
                e31 b0 = S2 != null ? e31.b0(S2) : e31.Y();
                TLRPC.Document document = starGift.getDocument();
                w21 q = document != null ? b0.q(document, str2) : b0.Q(R.raw.contact_check, 36, str2);
                q.u = true;
                q.j();
                break;
            case 17:
                ((yw7) this.b).Y(((acc) this.c).d);
                break;
            case 18:
                h08 h08Var = (h08) this.b;
                View view = (View) this.c;
                if (view instanceof t44) {
                    t44 t44Var = (t44) view;
                    t44Var.m();
                    h08Var.C0(t44Var, true);
                    break;
                }
                break;
            case 19:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, xd6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                r08 r08Var = (r08) this.b;
                zd9 zd9Var = (zd9) this.c;
                r08Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) r08Var.h(r08Var.f(), true, false, false).c;
                RectF f = r08Var.f();
                Object obj = r08Var.a.b;
                r08Var.w = new qx(byteBuffer, 0, f);
                r08Var.a(false);
                zd9Var.run();
                break;
            case 21:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                for (yk2 yk2Var : passcodeActivity.n.f) {
                    yk2Var.D(0.0f);
                }
                runnable.run();
                break;
            case 22:
                u18 u18Var = (u18) this.b;
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) u18Var.c;
                a8Var.setText(xd6.M0(!passcodeActivity2.E ? 2131747372 : 2131747373, null));
                a8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.w0();
                if (passcodeActivity2.p0()) {
                    passcodeActivity2.h.setInputType(524417);
                    hl.U3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 23:
                ((PasskeysActivity) this.b).Y((TL_account.Passkey) this.c);
                break;
            case 24:
                ((ggc) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 25:
                g48 g48Var = (g48) this.b;
                qk7 qk7Var = (qk7) this.c;
                int[] iArr = g48Var.y;
                byte b = qk7Var.a;
                if (b == 2) {
                    if (!(g48Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = g48Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) g48Var.H.get(i5);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    g48Var.G = tL_secureRequiredType;
                                    g48Var.S1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(g48Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = g48Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) g48Var.H.get(i6);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    g48Var.G = tL_secureRequiredType2;
                                    g48Var.S1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(g48Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = g48Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) g48Var.H.get(i7);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    g48Var.G = tL_secureRequiredType3;
                                    g48Var.S1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(g48Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = g48Var.H.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) g48Var.H.get(i8);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                g48Var.G = tL_secureRequiredType4;
                                g48Var.S1();
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(qk7Var.b)) {
                    g48Var.Z[0].setText(qk7Var.b);
                }
                if (!TextUtils.isEmpty(qk7Var.d)) {
                    g48Var.Z[1].setText(qk7Var.d);
                }
                if (!TextUtils.isEmpty(qk7Var.c)) {
                    g48Var.Z[2].setText(qk7Var.c);
                }
                if (!TextUtils.isEmpty(qk7Var.e)) {
                    g48Var.Z[7].setText(qk7Var.e);
                }
                int i9 = qk7Var.n;
                if (i9 != 0) {
                    if (i9 == 1) {
                        g48Var.x = "male";
                        g48Var.Z[4].setText(xd6.M0(2131747227, null));
                    } else if (i9 == 2) {
                        g48Var.x = "female";
                        g48Var.Z[4].setText(xd6.M0(2131747288, null));
                    }
                }
                if (!TextUtils.isEmpty(qk7Var.m)) {
                    String str3 = qk7Var.m;
                    g48Var.s = str3;
                    String str4 = (String) g48Var.Z0.get(str3);
                    if (str4 != null) {
                        g48Var.Z[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(qk7Var.l)) {
                    String str5 = qk7Var.l;
                    g48Var.w = str5;
                    String str6 = (String) g48Var.Z0.get(str5);
                    if (str6 != null) {
                        g48Var.Z[6].setText(str6);
                    }
                }
                int i10 = qk7Var.k;
                if (i10 > 0 && qk7Var.j > 0 && qk7Var.i > 0) {
                    g48Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(qk7Var.j), Integer.valueOf(qk7Var.i)));
                }
                int i11 = qk7Var.h;
                if (i11 <= 0 || (i = qk7Var.g) <= 0 || (i2 = qk7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    g48Var.Z[8].setText(xd6.M0(2131747213, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i11;
                    g48Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(qk7Var.g), Integer.valueOf(qk7Var.f)));
                    break;
                }
                break;
            case 26:
                g48 g48Var2 = (g48) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    g48Var2.K = password;
                    if (TwoStepVerificationActivity.a0(password, false)) {
                        TwoStepVerificationActivity.e0(g48Var2.K);
                        g48Var2.U1();
                        if (g48Var2.a0[0].getVisibility() == 0) {
                            g48Var2.Z[0].requestFocus();
                            hl.F3(g48Var2.Z[0]);
                        }
                        if (g48Var2.O0 == 1) {
                            g48Var2.D1(true);
                            break;
                        }
                    } else {
                        jj.u0(g48Var2.getParentActivity(), xd6.M0(2131743467, null), true);
                        break;
                    }
                }
                break;
            case 27:
                g48 g48Var3 = (g48) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    g48Var3.g1 = true;
                    g48Var3.M0(true);
                    g48Var3.finishFragment();
                    break;
                } else {
                    g48Var3.P1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        jj.u0(g48Var3.getParentActivity(), xd6.M0(2131743467, null), true);
                        break;
                    } else {
                        g48Var3.O1(xd6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 28:
                ((b48) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                break;
            default:
                p pVar = (p) this.b;
                View view2 = (View) this.c;
                pVar.I0(false);
                view2.callOnClick();
                break;
        }
    }
}
