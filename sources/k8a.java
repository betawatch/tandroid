// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k8a implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t8a b;

    public /* synthetic */ k8a(t8a t8aVar, byte b) {
        this.a = b;
        this.b = t8aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // rjf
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
        t8a t8aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                y05 y05Var = t8aVar.Y1;
                FrameLayout frameLayout = t8aVar.j2;
                boolean z2 = t8aVar.U1;
                boolean z3 = t8aVar.V1;
                fwc fwcVar = t8aVar.W1;
                String str = t8aVar.Z1;
                boolean z4 = t8aVar.R1;
                int i4 = t8aVar.S1;
                gg7 w1 = gg7.w1(i4);
                long j = t8aVar.T1;
                long Q1 = w1.Q1(j);
                arrayList.add(aff.j(-1, t8aVar.b2));
                if (Q1 <= 0) {
                    z = 0;
                    arrayList.add(aff.j(-2, t8aVar.n2));
                    arrayList.add(aff.F(pm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (fwcVar != null) {
                    if (!fwcVar.can_upgrade || z4) {
                        arrayList.add(aff.D(-5, null));
                    } else {
                        arrayList.add(aff.D(-3, null));
                        int i5 = z4 ? 2131749720 : 2131749744;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) fwcVar.upgrade_stars);
                        aff i6 = aff.i(2, n2b.j1(z, rf6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(t8aVar.l2);
                        arrayList.add(i6);
                        if (z3) {
                            I2 = rf6.a0(null, null, j < 0 ? 2131749971 : 2131749970, str);
                        } else if (z2) {
                            I2 = rf6.a0(null, null, j < 0 ? 2131749739 : 2131749723, str);
                        } else {
                            if (z4) {
                                a02 = rf6.M0(2131749719, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = rf6.a0(null, null, j >= 0 ? 2131749722 : 2131749738, str);
                            }
                            I2 = pm.I2(pm.S2(a02, -1, i3, new m8a(t8aVar, (byte) 3), null), true);
                        }
                        aff D = aff.D(-5, I2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    aff i7 = aff.i(1, rf6.M0(z4 ? 2131750063 : 2131750068, null));
                    i7.N(t8aVar.k2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750062;
                    } else if (j < 0) {
                        i2 = 2131750067;
                    } else {
                        i = 0;
                        a0 = rf6.a0(null, null, 2131750064, str);
                        arrayList.add(aff.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = fwcVar.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder I22 = pm.I2(pm.S2(rf6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new m8a(t8aVar, (byte) 4), null), true);
                            arrayList.add(aff.j(-43, frameLayout));
                            arrayList.add(aff.D(-44, I22));
                        }
                    }
                    a0 = rf6.M0(i2, null);
                    i = 0;
                    arrayList.add(aff.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (Q1 <= 0) {
                        arrayList.add(aff.D(-3, rf6.a0(null, null, 2131749996, str)));
                    }
                    if (y05Var != null && y05Var.c != null) {
                        aff i9 = aff.i(3, n2b.j1(false, rf6.a0(null, null, 2131749995, Integer.valueOf((int) y05Var.g())), 0.78f, null));
                        i9.N(t8aVar.m2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.E(l0b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(aff.D(-7, TextUtils.concat(n2b.j1(false, rf6.V(null, null, 2131749994, spannableStringBuilder), 0.66f, null), " ", pm.J2(pm.S2(rf6.M0(2131749993, null), -1, 0, new m8a(t8aVar, (byte) 5), null), true, pm.M(2.6666667f), pm.M(1.0f)))));
                    }
                }
                if (t8aVar.I1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                fwc fwcVar2 = t8aVar.W1;
                p8a p8aVar = t8aVar.n2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            pm.x1(p8aVar);
                            t8aVar.dismiss();
                            j41 V0 = t8aVar.V0();
                            if (V0 != null && fwcVar2 != null && fwcVar2.limited_per_user) {
                                V0.R(roe.b(fwcVar2), pm.X2(rf6.H(',', "Gift2PerUserLimit", fwcVar2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        pm.x1(p8aVar);
                        t8aVar.dismiss();
                        l0b v = l0b.v(t8aVar.S1, false);
                        int i10 = v.a;
                        if (fwcVar2 != null && v.D) {
                            fwcVar2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            wi7 c0 = wi7.c0(i10);
                            c0.a.b(new lh7(c0, arrayList2, i11, j2));
                            ws7.f(i10).k(ws7.O3, fwcVar2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = t8aVar.a2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pm.x1(p8aVar);
                    t8aVar.dismiss();
                }
                t8aVar.i2.setLoading(false);
                break;
        }
    }
}
