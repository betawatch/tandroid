// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h8a implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8a b;

    public /* synthetic */ h8a(s8a s8aVar, byte b) {
        this.a = b;
        this.b = s8aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // ggc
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
        CharSequence E2;
        byte b = this.a;
        s8a s8aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                hy4 hy4Var = s8aVar.Z1;
                FrameLayout frameLayout = s8aVar.k2;
                boolean z2 = s8aVar.V1;
                boolean z3 = s8aVar.W1;
                TL_stars.StarGift starGift = s8aVar.X1;
                String str = s8aVar.a2;
                boolean z4 = s8aVar.S1;
                int i4 = s8aVar.T1;
                ef7 s1 = ef7.s1(i4);
                long j = s8aVar.U1;
                long M1 = s1.M1(j);
                arrayList.add(acc.j(-1, s8aVar.c2));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(acc.j(-2, s8aVar.o2));
                    arrayList.add(acc.D(hl.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(acc.B(-5, null));
                    } else {
                        arrayList.add(acc.B(-3, null));
                        int i5 = z4 ? 2131749792 : 2131749816;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        acc i6 = acc.i(2, h3b.a1(z, xd6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.L(s8aVar.m2);
                        arrayList.add(i6);
                        if (z3) {
                            E2 = xd6.a0(null, null, j < 0 ? 2131750044 : 2131750043, str);
                        } else if (z2) {
                            E2 = xd6.a0(null, null, j < 0 ? 2131749811 : 2131749795, str);
                        } else {
                            if (z4) {
                                a02 = xd6.M0(2131749791, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = xd6.a0(null, null, j >= 0 ? 2131749794 : 2131749810, str);
                            }
                            E2 = hl.E2(hl.O2(a02, -1, i3, new j8a(s8aVar, (byte) 2), null), true);
                        }
                        acc B = acc.B(-5, E2);
                        B.g = (z2 || z3) ? false : true;
                        arrayList.add(B);
                    }
                    acc i7 = acc.i(1, xd6.M0(z4 ? 2131750136 : 2131750141, null));
                    i7.L(s8aVar.l2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750135;
                    } else if (j < 0) {
                        i2 = 2131750140;
                    } else {
                        i = 0;
                        a0 = xd6.a0(null, null, 2131750137, str);
                        arrayList.add(acc.B(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder E22 = hl.E2(hl.O2(xd6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new j8a(s8aVar, (byte) 3), null), true);
                            arrayList.add(acc.j(-43, frameLayout));
                            arrayList.add(acc.B(-44, E22));
                        }
                    }
                    a0 = xd6.M0(i2, null);
                    i = 0;
                    arrayList.add(acc.B(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(acc.B(-3, xd6.a0(null, null, 2131750069, str)));
                    }
                    if (hy4Var != null && (hy4Var.c != null || hy4Var.d != null)) {
                        acc i9 = acc.i(3, h3b.a1(false, xd6.a0(null, null, 2131750068, Integer.valueOf((int) hy4Var.g())), 0.78f, null));
                        i9.L(s8aVar.n2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.E(e1b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(acc.B(-7, TextUtils.concat(h3b.a1(false, xd6.V(null, null, 2131750067, spannableStringBuilder), 0.66f, null), " ", hl.F2(hl.O2(xd6.M0(2131750066, null), -1, 0, new j8a(s8aVar, (byte) 4), null), true, hl.M(2.6666667f), hl.M(1.0f)))));
                    }
                }
                if (s8aVar.J1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = s8aVar.X1;
                n8a n8aVar = s8aVar.o2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            hl.u1(n8aVar);
                            s8aVar.dismiss();
                            e31 a1 = s8aVar.a1();
                            if (a1 != null && starGift2 != null && starGift2.limited_per_user) {
                                a1.R(starGift2.getDocument(), hl.T2(xd6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        hl.u1(n8aVar);
                        s8aVar.dismiss();
                        e1b v = e1b.v(s8aVar.T1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            uh7 a03 = uh7.a0(i10);
                            a03.a.c(new dg7(a03, arrayList2, i11, j2));
                            lq7.f(i10).k(lq7.J3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = s8aVar.b2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    hl.u1(n8aVar);
                    s8aVar.dismiss();
                }
                s8aVar.j2.setLoading(false);
                break;
        }
    }
}
