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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rp7(Object obj, Object obj2, byte b) {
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
                tp7 tp7Var = (tp7) this.b;
                String str = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str));
                intent.putExtra("sms_body", of6.a0(null, null, 2131748862, "https://telegram.org/dl"));
                tp7Var.getContext().startActivity(intent);
                break;
            case 1:
                tp7 tp7Var2 = (tp7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                tp7Var2.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(user.id));
                    break;
                }
                break;
            case 2:
                ((t65) this.b).a((TLRPC.User) this.c);
                break;
            case 3:
                wq7 wq7Var = (wq7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = wq7Var.c;
                tq7[] tq7VarArr = wq7Var.b;
                HashSet hashSet = wq7Var.e;
                HashSet hashSet2 = wq7Var.d;
                if (!wq7Var.h) {
                    wq7Var.n = false;
                    if (tLObject instanceof TL_feed.TL_interestCategories) {
                        TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                        arrayList.clear();
                        arrayList.addAll(tL_interestCategories.categories);
                        if (!wq7Var.f && hashSet2.equals(hashSet)) {
                            hashSet2.clear();
                            hashSet2.addAll(tL_interestCategories.selected);
                            hashSet.clear();
                            hashSet.addAll(tL_interestCategories.selected);
                        }
                        wq7Var.s1(false);
                        wq7.r1(tq7VarArr[0]);
                        break;
                    } else {
                        wq7Var.r = true;
                        wq7.r1(tq7VarArr[0]);
                        break;
                    }
                }
                break;
            case 4:
                ((fr7) this.b).a.presentFragment(bw1.ga(((TLRPC.User) this.c).id));
                break;
            case 5:
                ((fr7) this.b).a.presentFragment(ProfileActivity.Q2(((TLRPC.User[]) this.c)[0].id));
                break;
            case 6:
                k11.r(((fr7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                break;
            case 7:
                ((f85) this.b).a((TLRPC.User) this.c);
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
                    ue4.g(e, true);
                    return;
                }
            case 10:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        break;
                    } catch (Exception e3) {
                        ue4.g(e3, true);
                        return;
                    }
                }
                break;
            case 11:
                eu7 eu7Var = (eu7) this.b;
                if (eu7Var.s.remove((String) this.c)) {
                    eu7Var.Z(true);
                    break;
                }
                break;
            case 12:
                ((cv8) this.b).x((HashSet) this.c);
                break;
            case 13:
                eu7 eu7Var2 = (eu7) this.b;
                zl6 zl6Var = (zl6) this.c;
                ArrayList arrayList2 = eu7Var2.b;
                ArrayList arrayList3 = eu7Var2.a;
                int m = zl6Var.m();
                boolean z = false;
                for (int i3 = 0; i3 < m; i3++) {
                    zl6Var.j(i3);
                    ArrayList arrayList4 = (ArrayList) zl6Var.n(i3);
                    int size = arrayList4.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        s87 s87Var = (s87) arrayList4.get(i4);
                        boolean z2 = s87Var.J;
                        TLRPC.Message message = s87Var.k;
                        if (z2) {
                            j = s87.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            j = j2 != 0 ? -j2 : 0L;
                        }
                        SparseArray sparseArray = (SparseArray) eu7Var2.c.f(j);
                        if (sparseArray != null) {
                            s87 s87Var2 = (s87) sparseArray.get(s87Var.e1());
                            if (s87Var2 != null && (s87Var2.I || s87Var2.J)) {
                                s87Var2 = null;
                            }
                            if (s87Var2 != null) {
                                sparseArray.put(s87Var.e1(), s87Var);
                                int indexOf = arrayList3.indexOf(s87Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, s87Var);
                                }
                                int indexOf2 = arrayList2.indexOf(s87Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, s87Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    eu7Var2.Z(false);
                    break;
                }
                break;
            case 14:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                break;
            case 15:
                ky0[] ky0VarArr = (ky0[]) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ky0VarArr[0] = null;
                rv7.a = null;
                zArr[0] = true;
                break;
            case 16:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str2 = (String) this.c;
                e S2 = LaunchActivity.S();
                b41 b0 = S2 != null ? b41.b0(S2) : b41.Y();
                TLRPC.Document document = starGift.getDocument();
                t31 q = document != null ? b0.q(document, str2) : b0.Q(R.raw.contact_check, 36, str2);
                q.u = true;
                q.j();
                break;
            case 17:
                ((sy7) this.b).Z(((bec) this.c).d);
                break;
            case 18:
                b28 b28Var = (b28) this.b;
                View view = (View) this.c;
                if (view instanceof j64) {
                    j64 j64Var = (j64) view;
                    j64Var.m();
                    b28Var.E0(j64Var, true);
                    break;
                }
                break;
            case 19:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, of6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                l28 l28Var = (l28) this.b;
                tf9 tf9Var = (tf9) this.c;
                l28Var.v = true;
                ByteBuffer byteBuffer = (ByteBuffer) l28Var.h(l28Var.f(), true, false, false).c;
                RectF f = l28Var.f();
                Object obj = l28Var.a.b;
                l28Var.w = new dy(byteBuffer, 0, f);
                l28Var.a(false);
                tf9Var.run();
                break;
            case 21:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                Runnable runnable = (Runnable) this.c;
                for (em2 em2Var : passcodeActivity.n.f) {
                    em2Var.E(0.0f);
                }
                runnable.run();
                break;
            case 22:
                n38 n38Var = (n38) this.b;
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity2 = (PasscodeActivity) n38Var.c;
                a8Var.setText(of6.M0(!passcodeActivity2.E ? 2131747367 : 2131747368, null));
                a8Var.setIcon(!passcodeActivity2.E ? R.drawable.msg_permissions : R.drawable.msg_pin_code);
                passcodeActivity2.x0();
                if (passcodeActivity2.q0()) {
                    passcodeActivity2.h.setInputType(524417);
                    ol.U3(passcodeActivity2.s, true, 0.1f, true, false);
                    break;
                }
                break;
            case 23:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                break;
            case 24:
                ((iic) this.b).a(null, ((Throwable) this.c).getMessage());
                break;
            case 25:
                a68 a68Var = (a68) this.b;
                gm7 gm7Var = (gm7) this.c;
                int[] iArr = a68Var.y;
                byte b = gm7Var.a;
                if (b == 2) {
                    if (!(a68Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = a68Var.H.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) a68Var.H.get(i5);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    a68Var.G = tL_secureRequiredType;
                                    a68Var.T1();
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(a68Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = a68Var.H.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) a68Var.H.get(i6);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    a68Var.G = tL_secureRequiredType2;
                                    a68Var.T1();
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(a68Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = a68Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) a68Var.H.get(i7);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    a68Var.G = tL_secureRequiredType3;
                                    a68Var.T1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(a68Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = a68Var.H.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) a68Var.H.get(i8);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                a68Var.G = tL_secureRequiredType4;
                                a68Var.T1();
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.b)) {
                    a68Var.Z[0].setText(gm7Var.b);
                }
                if (!TextUtils.isEmpty(gm7Var.d)) {
                    a68Var.Z[1].setText(gm7Var.d);
                }
                if (!TextUtils.isEmpty(gm7Var.c)) {
                    a68Var.Z[2].setText(gm7Var.c);
                }
                if (!TextUtils.isEmpty(gm7Var.e)) {
                    a68Var.Z[7].setText(gm7Var.e);
                }
                int i9 = gm7Var.n;
                if (i9 != 0) {
                    if (i9 == 1) {
                        a68Var.x = "male";
                        a68Var.Z[4].setText(of6.M0(2131747222, null));
                    } else if (i9 == 2) {
                        a68Var.x = "female";
                        a68Var.Z[4].setText(of6.M0(2131747283, null));
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.m)) {
                    String str3 = gm7Var.m;
                    a68Var.s = str3;
                    String str4 = (String) a68Var.Z0.get(str3);
                    if (str4 != null) {
                        a68Var.Z[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.l)) {
                    String str5 = gm7Var.l;
                    a68Var.w = str5;
                    String str6 = (String) a68Var.Z0.get(str5);
                    if (str6 != null) {
                        a68Var.Z[6].setText(str6);
                    }
                }
                int i10 = gm7Var.k;
                if (i10 > 0 && gm7Var.j > 0 && gm7Var.i > 0) {
                    a68Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i10), Integer.valueOf(gm7Var.j), Integer.valueOf(gm7Var.i)));
                }
                int i11 = gm7Var.h;
                if (i11 <= 0 || (i = gm7Var.g) <= 0 || (i2 = gm7Var.f) <= 0) {
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    a68Var.Z[8].setText(of6.M0(2131747208, null));
                    break;
                } else {
                    iArr[0] = i2;
                    iArr[1] = i;
                    iArr[2] = i11;
                    a68Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i11), Integer.valueOf(gm7Var.g), Integer.valueOf(gm7Var.f)));
                    break;
                }
                break;
            case 26:
                a68 a68Var2 = (a68) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    a68Var2.K = password;
                    if (TwoStepVerificationActivity.b0(password, false)) {
                        TwoStepVerificationActivity.f0(a68Var2.K);
                        a68Var2.V1();
                        if (a68Var2.a0[0].getVisibility() == 0) {
                            a68Var2.Z[0].requestFocus();
                            ol.F3(a68Var2.Z[0]);
                        }
                        if (a68Var2.O0 == 1) {
                            a68Var2.E1(true);
                            break;
                        }
                    } else {
                        qj.u0(a68Var2.getParentActivity(), of6.M0(2131743461, null), true);
                        break;
                    }
                }
                break;
            case 27:
                a68 a68Var3 = (a68) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    a68Var3.g1 = true;
                    a68Var3.N0(true);
                    a68Var3.finishFragment();
                    break;
                } else {
                    a68Var3.Q1(false, false);
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        qj.u0(a68Var3.getParentActivity(), of6.M0(2131743461, null), true);
                        break;
                    } else {
                        a68Var3.P1(of6.M0(R.string.AppName, null), tL_error.text);
                        break;
                    }
                }
            case 28:
                ((v58) this.b).a.L = ((TLRPC.TL_error) this.c).text;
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
