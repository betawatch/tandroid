// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nda implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yda b;

    public /* synthetic */ nda(yda ydaVar, byte b) {
        this.a = b;
        this.b = ydaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // qmc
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
        yda ydaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                h25 h25Var = ydaVar.V1;
                FrameLayout frameLayout = ydaVar.g2;
                boolean z2 = ydaVar.R1;
                boolean z3 = ydaVar.S1;
                TL_stars.StarGift starGift = ydaVar.T1;
                String str = ydaVar.W1;
                boolean z4 = ydaVar.O1;
                int i4 = ydaVar.P1;
                lj7 s1 = lj7.s1(i4);
                long j = ydaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(gic.j(-1, ydaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(gic.j(-2, ydaVar.k2));
                    arrayList.add(gic.F(bm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(gic.D(-5, null));
                    } else {
                        arrayList.add(gic.D(-3, null));
                        int i5 = z4 ? 2131749791 : 2131749815;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        gic i6 = gic.i(2, j9b.c1(z, hi6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(ydaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            G2 = hi6.a0(null, null, j < 0 ? 2131750042 : 2131750041, str);
                        } else if (z2) {
                            G2 = hi6.a0(null, null, j < 0 ? 2131749810 : 2131749794, str);
                        } else {
                            if (z4) {
                                a02 = hi6.M0(2131749790, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = hi6.a0(null, null, j >= 0 ? 2131749793 : 2131749809, str);
                            }
                            G2 = bm.G2(bm.Q2(a02, -1, i3, new pda(ydaVar, (byte) 2), null), true);
                        }
                        gic D = gic.D(-5, G2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    gic i7 = gic.i(1, hi6.M0(z4 ? 2131750134 : 2131750139, null));
                    i7.N(ydaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750133;
                    } else if (j < 0) {
                        i2 = 2131750138;
                    } else {
                        i = 0;
                        a0 = hi6.a0(null, null, 2131750135, str);
                        arrayList.add(gic.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder G22 = bm.G2(bm.Q2(hi6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new pda(ydaVar, (byte) 3), null), true);
                            arrayList.add(gic.j(-43, frameLayout));
                            arrayList.add(gic.D(-44, G22));
                        }
                    }
                    a0 = hi6.M0(i2, null);
                    i = 0;
                    arrayList.add(gic.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(gic.D(-3, hi6.a0(null, null, 2131750067, str)));
                    }
                    if (h25Var != null && (h25Var.c != null || h25Var.d != null)) {
                        gic i9 = gic.i(3, j9b.c1(false, hi6.a0(null, null, 2131750066, Integer.valueOf((int) h25Var.g())), 0.78f, null));
                        i9.N(ydaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.E(d7b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new dic(bm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(gic.D(-7, TextUtils.concat(j9b.c1(false, hi6.V(null, null, 2131750065, spannableStringBuilder), 0.66f, null), " ", bm.H2(bm.Q2(hi6.M0(2131750064, null), -1, 0, new pda(ydaVar, (byte) 4), null), true, bm.M(2.6666667f), bm.M(1.0f)))));
                    }
                }
                if (ydaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = ydaVar.T1;
                tda tdaVar = ydaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            bm.w1(tdaVar);
                            ydaVar.dismiss();
                            m41 U0 = ydaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), bm.V2(hi6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        bm.w1(tdaVar);
                        ydaVar.dismiss();
                        d7b v = d7b.v(ydaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            zl7 a03 = zl7.a0(i10);
                            a03.a.b(new qk7(a03, arrayList2, i11, j2));
                            rv7.f(i10).k(rv7.L3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = ydaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    bm.w1(tdaVar);
                    ydaVar.dismiss();
                }
                ydaVar.f2.setLoading(false);
                break;
        }
    }
}
