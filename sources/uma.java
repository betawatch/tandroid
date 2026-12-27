// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uma implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fna b;

    public /* synthetic */ uma(fna fnaVar, byte b) {
        this.a = b;
        this.b = fnaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // jhe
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
        CharSequence I2;
        byte b = this.a;
        fna fnaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                p75 p75Var = fnaVar.Y1;
                FrameLayout frameLayout = fnaVar.j2;
                boolean z2 = fnaVar.U1;
                boolean z3 = fnaVar.V1;
                TL_stars.StarGift starGift = fnaVar.W1;
                String str = fnaVar.Z1;
                boolean z4 = fnaVar.R1;
                int i4 = fnaVar.S1;
                kq7 w1 = kq7.w1(i4);
                long j = fnaVar.T1;
                long Q1 = w1.Q1(j);
                arrayList.add(lce.j(-1, fnaVar.b2));
                if (Q1 <= 0) {
                    z = 0;
                    arrayList.add(lce.j(-2, fnaVar.n2));
                    arrayList.add(lce.F(an.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(lce.D(-5, null));
                    } else {
                        arrayList.add(lce.D(-3, null));
                        int i5 = z4 ? 2131749720 : 2131749744;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        lce i6 = lce.i(2, wib.j1(z, qo6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(fnaVar.l2);
                        arrayList.add(i6);
                        if (z3) {
                            I2 = qo6.a0(null, null, j < 0 ? 2131749971 : 2131749970, str);
                        } else if (z2) {
                            I2 = qo6.a0(null, null, j < 0 ? 2131749739 : 2131749723, str);
                        } else {
                            if (z4) {
                                a02 = qo6.M0(2131749719, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = qo6.a0(null, null, j >= 0 ? 2131749722 : 2131749738, str);
                            }
                            I2 = an.I2(an.S2(a02, -1, i3, new wma(fnaVar, (byte) 2), null), true);
                        }
                        lce D = lce.D(-5, I2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    lce i7 = lce.i(1, qo6.M0(z4 ? 2131750063 : 2131750068, null));
                    i7.N(fnaVar.k2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750062;
                    } else if (j < 0) {
                        i2 = 2131750067;
                    } else {
                        i = 0;
                        a0 = qo6.a0(null, null, 2131750064, str);
                        arrayList.add(lce.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder I22 = an.I2(an.S2(qo6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new wma(fnaVar, (byte) 3), null), true);
                            arrayList.add(lce.j(-43, frameLayout));
                            arrayList.add(lce.D(-44, I22));
                        }
                    }
                    a0 = qo6.M0(i2, null);
                    i = 0;
                    arrayList.add(lce.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (Q1 <= 0) {
                        arrayList.add(lce.D(-3, qo6.a0(null, null, 2131749996, str)));
                    }
                    if (p75Var != null && (p75Var.c != null || p75Var.d != null)) {
                        lce i9 = lce.i(3, wib.j1(false, qo6.a0(null, null, 2131749995, Integer.valueOf((int) p75Var.g())), 0.78f, null));
                        i9.N(fnaVar.m2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.E(sgb.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(lce.D(-7, TextUtils.concat(wib.j1(false, qo6.V(null, null, 2131749994, spannableStringBuilder), 0.66f, null), " ", an.J2(an.S2(qo6.M0(2131749993, null), -1, 0, new wma(fnaVar, (byte) 4), null), true, an.M(2.6666667f), an.M(1.0f)))));
                    }
                }
                if (fnaVar.I1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = fnaVar.W1;
                ana anaVar = fnaVar.n2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            an.x1(anaVar);
                            fnaVar.dismiss();
                            x51 V0 = fnaVar.V0();
                            if (V0 != null && starGift2 != null && starGift2.limited_per_user) {
                                V0.R(starGift2.getDocument(), an.X2(qo6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        an.x1(anaVar);
                        fnaVar.dismiss();
                        sgb v = sgb.v(fnaVar.S1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            at7 b0 = at7.b0(i10);
                            b0.a.b(new pr7(b0, arrayList2, i11, j2));
                            e38.f(i10).k(e38.O3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = fnaVar.a2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    an.x1(anaVar);
                    fnaVar.dismiss();
                }
                fnaVar.i2.setLoading(false);
                break;
        }
    }
}
