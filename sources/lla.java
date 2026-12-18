// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lla implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wla b;

    public /* synthetic */ lla(wla wlaVar, byte b) {
        this.a = b;
        this.b = wlaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        int i;
        String a0;
        int i2;
        int i3;
        String a02;
        CharSequence G2;
        byte b = this.a;
        wla wlaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                m65 m65Var = wlaVar.Y1;
                FrameLayout frameLayout = wlaVar.j2;
                boolean z2 = wlaVar.U1;
                boolean z3 = wlaVar.V1;
                TL_stars.StarGift starGift = wlaVar.W1;
                String str = wlaVar.Z1;
                boolean z4 = wlaVar.R1;
                int i4 = wlaVar.S1;
                ep7 s1 = ep7.s1(i4);
                long j = wlaVar.T1;
                long M1 = s1.M1(j);
                arrayList.add(zqc.j(-1, wlaVar.b2));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(zqc.j(-2, wlaVar.n2));
                    arrayList.add(zqc.F(cm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(zqc.D(-5, null));
                    } else {
                        arrayList.add(zqc.D(-3, null));
                        int i5 = z4 ? 2131749767 : 2131749791;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        zqc i6 = zqc.i(2, fhb.j1(z, on6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(wlaVar.l2);
                        arrayList.add(i6);
                        if (z3) {
                            G2 = on6.a0(null, null, j < 0 ? 2131750018 : 2131750017, str);
                        } else if (z2) {
                            G2 = on6.a0(null, null, j < 0 ? 2131749786 : 2131749770, str);
                        } else {
                            if (z4) {
                                a02 = on6.M0(2131749766, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = on6.a0(null, null, j >= 0 ? 2131749769 : 2131749785, str);
                            }
                            G2 = cm.G2(cm.Q2(a02, -1, i3, new nla(wlaVar, (byte) 2), null), true);
                        }
                        zqc D = zqc.D(-5, G2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    zqc i7 = zqc.i(1, on6.M0(z4 ? 2131750110 : 2131750115, null));
                    i7.N(wlaVar.k2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750109;
                    } else if (j < 0) {
                        i2 = 2131750114;
                    } else {
                        i = 0;
                        a0 = on6.a0(null, null, 2131750111, str);
                        arrayList.add(zqc.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder G22 = cm.G2(cm.Q2(on6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new nla(wlaVar, (byte) 3), null), true);
                            arrayList.add(zqc.j(-43, frameLayout));
                            arrayList.add(zqc.D(-44, G22));
                        }
                    }
                    a0 = on6.M0(i2, null);
                    i = 0;
                    arrayList.add(zqc.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(zqc.D(-3, on6.a0(null, null, 2131750043, str)));
                    }
                    if (m65Var != null && (m65Var.c != null || m65Var.d != null)) {
                        zqc i9 = zqc.i(3, fhb.j1(false, on6.a0(null, null, 2131750042, Integer.valueOf((int) m65Var.g())), 0.78f, null));
                        i9.N(wlaVar.m2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.E(afb.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(zqc.D(-7, TextUtils.concat(fhb.j1(false, on6.V(null, null, 2131750041, spannableStringBuilder), 0.66f, null), " ", cm.H2(cm.Q2(on6.M0(2131750040, null), -1, 0, new nla(wlaVar, (byte) 4), null), true, cm.M(2.6666667f), cm.M(1.0f)))));
                    }
                }
                if (wlaVar.I1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = wlaVar.W1;
                rla rlaVar = wlaVar.n2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            cm.w1(rlaVar);
                            wlaVar.dismiss();
                            d51 U0 = wlaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), cm.V2(on6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        cm.w1(rlaVar);
                        wlaVar.dismiss();
                        afb v = afb.v(wlaVar.S1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            sr7 a03 = sr7.a0(i10);
                            a03.a.b(new kq7(a03, arrayList2, i11, j2));
                            v18.f(i10).k(v18.L3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = wlaVar.a2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    cm.w1(rlaVar);
                    wlaVar.dismiss();
                }
                wlaVar.i2.setLoading(false);
                break;
        }
    }
}
