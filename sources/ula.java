// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ula implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fma b;

    public /* synthetic */ ula(fma fmaVar, byte b) {
        this.a = b;
        this.b = fmaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // xfe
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
        fma fmaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o75 o75Var = fmaVar.Y1;
                FrameLayout frameLayout = fmaVar.j2;
                boolean z2 = fmaVar.U1;
                boolean z3 = fmaVar.V1;
                TL_stars.StarGift starGift = fmaVar.W1;
                String str = fmaVar.Z1;
                boolean z4 = fmaVar.R1;
                int i4 = fmaVar.S1;
                wp7 w1 = wp7.w1(i4);
                long j = fmaVar.T1;
                long Q1 = w1.Q1(j);
                arrayList.add(zae.j(-1, fmaVar.b2));
                if (Q1 <= 0) {
                    z = 0;
                    arrayList.add(zae.j(-2, fmaVar.n2));
                    arrayList.add(zae.F(an.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(zae.D(-5, null));
                    } else {
                        arrayList.add(zae.D(-3, null));
                        int i5 = z4 ? 2131749720 : 2131749744;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        zae i6 = zae.i(2, xhb.j1(z, oo6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(fmaVar.l2);
                        arrayList.add(i6);
                        if (z3) {
                            I2 = oo6.a0(null, null, j < 0 ? 2131749971 : 2131749970, str);
                        } else if (z2) {
                            I2 = oo6.a0(null, null, j < 0 ? 2131749739 : 2131749723, str);
                        } else {
                            if (z4) {
                                a02 = oo6.M0(2131749719, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = oo6.a0(null, null, j >= 0 ? 2131749722 : 2131749738, str);
                            }
                            I2 = an.I2(an.S2(a02, -1, i3, new wla(fmaVar, (byte) 2), null), true);
                        }
                        zae D = zae.D(-5, I2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    zae i7 = zae.i(1, oo6.M0(z4 ? 2131750063 : 2131750068, null));
                    i7.N(fmaVar.k2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750062;
                    } else if (j < 0) {
                        i2 = 2131750067;
                    } else {
                        i = 0;
                        a0 = oo6.a0(null, null, 2131750064, str);
                        arrayList.add(zae.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder I22 = an.I2(an.S2(oo6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new wla(fmaVar, (byte) 3), null), true);
                            arrayList.add(zae.j(-43, frameLayout));
                            arrayList.add(zae.D(-44, I22));
                        }
                    }
                    a0 = oo6.M0(i2, null);
                    i = 0;
                    arrayList.add(zae.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (Q1 <= 0) {
                        arrayList.add(zae.D(-3, oo6.a0(null, null, 2131749996, str)));
                    }
                    if (o75Var != null && (o75Var.c != null || o75Var.d != null)) {
                        zae i9 = zae.i(3, xhb.j1(false, oo6.a0(null, null, 2131749995, Integer.valueOf((int) o75Var.g())), 0.78f, null));
                        i9.N(fmaVar.m2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.E(tfb.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new wae(an.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(zae.D(-7, TextUtils.concat(xhb.j1(false, oo6.V(null, null, 2131749994, spannableStringBuilder), 0.66f, null), " ", an.J2(an.S2(oo6.M0(2131749993, null), -1, 0, new wla(fmaVar, (byte) 4), null), true, an.M(2.6666667f), an.M(1.0f)))));
                    }
                }
                if (fmaVar.I1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = fmaVar.W1;
                ama amaVar = fmaVar.n2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            an.x1(amaVar);
                            fmaVar.dismiss();
                            w51 V0 = fmaVar.V0();
                            if (V0 != null && starGift2 != null && starGift2.limited_per_user) {
                                V0.R(starGift2.getDocument(), an.X2(oo6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        an.x1(amaVar);
                        fmaVar.dismiss();
                        tfb v = tfb.v(fmaVar.S1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            ms7 b0 = ms7.b0(i10);
                            b0.a.b(new br7(b0, arrayList2, i11, j2));
                            q28.f(i10).k(239, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = fmaVar.a2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    an.x1(amaVar);
                    fmaVar.dismiss();
                }
                fmaVar.i2.setLoading(false);
                break;
        }
    }
}
