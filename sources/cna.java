// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cna implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nna b;

    public /* synthetic */ cna(nna nnaVar, byte b) {
        this.a = b;
        this.b = nnaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // dyc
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
        CharSequence H2;
        byte b = this.a;
        nna nnaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                v75 v75Var = nnaVar.Y1;
                FrameLayout frameLayout = nnaVar.j2;
                boolean z2 = nnaVar.U1;
                boolean z3 = nnaVar.V1;
                TL_stars.StarGift starGift = nnaVar.W1;
                String str = nnaVar.Z1;
                boolean z4 = nnaVar.R1;
                int i4 = nnaVar.S1;
                pq7 v1 = pq7.v1(i4);
                long j = nnaVar.T1;
                long P1 = v1.P1(j);
                arrayList.add(htc.j(-1, nnaVar.b2));
                if (P1 <= 0) {
                    z = 0;
                    arrayList.add(htc.j(-2, nnaVar.n2));
                    arrayList.add(htc.F(cn.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(htc.D(-5, null));
                    } else {
                        arrayList.add(htc.D(-3, null));
                        int i5 = z4 ? 2131749721 : 2131749745;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        htc i6 = htc.i(2, djb.j1(z, xo6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(nnaVar.l2);
                        arrayList.add(i6);
                        if (z3) {
                            H2 = xo6.a0(null, null, j < 0 ? 2131749972 : 2131749971, str);
                        } else if (z2) {
                            H2 = xo6.a0(null, null, j < 0 ? 2131749740 : 2131749724, str);
                        } else {
                            if (z4) {
                                a02 = xo6.M0(2131749720, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = xo6.a0(null, null, j >= 0 ? 2131749723 : 2131749739, str);
                            }
                            H2 = cn.H2(cn.R2(a02, -1, i3, new ena(nnaVar, (byte) 2), null), true);
                        }
                        htc D = htc.D(-5, H2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    htc i7 = htc.i(1, xo6.M0(z4 ? 2131750064 : 2131750069, null));
                    i7.N(nnaVar.k2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750063;
                    } else if (j < 0) {
                        i2 = 2131750068;
                    } else {
                        i = 0;
                        a0 = xo6.a0(null, null, 2131750065, str);
                        arrayList.add(htc.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder H22 = cn.H2(cn.R2(xo6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new ena(nnaVar, (byte) 3), null), true);
                            arrayList.add(htc.j(-43, frameLayout));
                            arrayList.add(htc.D(-44, H22));
                        }
                    }
                    a0 = xo6.M0(i2, null);
                    i = 0;
                    arrayList.add(htc.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (P1 <= 0) {
                        arrayList.add(htc.D(-3, xo6.a0(null, null, 2131749997, str)));
                    }
                    if (v75Var != null && (v75Var.c != null || v75Var.d != null)) {
                        htc i9 = htc.i(3, djb.j1(false, xo6.a0(null, null, 2131749996, Integer.valueOf((int) v75Var.g())), 0.78f, null));
                        i9.N(nnaVar.m2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.E(ygb.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(htc.D(-7, TextUtils.concat(djb.j1(false, xo6.V(null, null, 2131749995, spannableStringBuilder), 0.66f, null), " ", cn.I2(cn.R2(xo6.M0(2131749994, null), -1, 0, new ena(nnaVar, (byte) 4), null), true, cn.M(2.6666667f), cn.M(1.0f)))));
                    }
                }
                if (nnaVar.I1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = nnaVar.W1;
                ina inaVar = nnaVar.n2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            cn.x1(inaVar);
                            nnaVar.dismiss();
                            d61 V0 = nnaVar.V0();
                            if (V0 != null && starGift2 != null && starGift2.limited_per_user) {
                                V0.R(starGift2.getDocument(), cn.W2(xo6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        cn.x1(inaVar);
                        nnaVar.dismiss();
                        ygb v = ygb.v(nnaVar.S1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            et7 a03 = et7.a0(i10);
                            a03.a.b(new vr7(a03, arrayList2, i11, j2));
                            j38.f(i10).k(j38.O3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = nnaVar.a2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    cn.x1(inaVar);
                    nnaVar.dismiss();
                }
                nnaVar.i2.setLoading(false);
                break;
        }
    }
}
