// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7a implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7a b;

    public /* synthetic */ a7a(l7a l7aVar, byte b) {
        this.a = b;
        this.b = l7aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // zec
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
        l7a l7aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                mx4 mx4Var = l7aVar.Z1;
                FrameLayout frameLayout = l7aVar.k2;
                boolean z2 = l7aVar.V1;
                boolean z3 = l7aVar.W1;
                TL_stars.StarGift starGift = l7aVar.X1;
                String str = l7aVar.a2;
                boolean z4 = l7aVar.S1;
                int i4 = l7aVar.T1;
                ce7 s1 = ce7.s1(i4);
                long j = l7aVar.U1;
                long M1 = s1.M1(j);
                arrayList.add(tac.j(-1, l7aVar.c2));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(tac.j(-2, l7aVar.o2));
                    arrayList.add(tac.D(gl.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(tac.B(-5, null));
                    } else {
                        arrayList.add(tac.B(-3, null));
                        int i5 = z4 ? 2131749792 : 2131749816;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        tac i6 = tac.i(2, b2b.a1(z, sc6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.L(l7aVar.m2);
                        arrayList.add(i6);
                        if (z3) {
                            E2 = sc6.a0(null, null, j < 0 ? 2131750044 : 2131750043, str);
                        } else if (z2) {
                            E2 = sc6.a0(null, null, j < 0 ? 2131749811 : 2131749795, str);
                        } else {
                            if (z4) {
                                a02 = sc6.M0(2131749791, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = sc6.a0(null, null, j >= 0 ? 2131749794 : 2131749810, str);
                            }
                            E2 = gl.E2(gl.O2(a02, -1, i3, new c7a(l7aVar, (byte) 2), null), true);
                        }
                        tac B = tac.B(-5, E2);
                        B.g = (z2 || z3) ? false : true;
                        arrayList.add(B);
                    }
                    tac i7 = tac.i(1, sc6.M0(z4 ? 2131750136 : 2131750141, null));
                    i7.L(l7aVar.l2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750135;
                    } else if (j < 0) {
                        i2 = 2131750140;
                    } else {
                        i = 0;
                        a0 = sc6.a0(null, null, 2131750137, str);
                        arrayList.add(tac.B(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder E22 = gl.E2(gl.O2(sc6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new c7a(l7aVar, (byte) 3), null), true);
                            arrayList.add(tac.j(-43, frameLayout));
                            arrayList.add(tac.B(-44, E22));
                        }
                    }
                    a0 = sc6.M0(i2, null);
                    i = 0;
                    arrayList.add(tac.B(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(tac.B(-3, sc6.a0(null, null, 2131750069, str)));
                    }
                    if (mx4Var != null && (mx4Var.c != null || mx4Var.d != null)) {
                        tac i9 = tac.i(3, b2b.a1(false, sc6.a0(null, null, 2131750068, Integer.valueOf((int) mx4Var.g())), 0.78f, null));
                        i9.L(l7aVar.n2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.E(wza.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(tac.B(-7, TextUtils.concat(b2b.a1(false, sc6.V(null, null, 2131750067, spannableStringBuilder), 0.66f, null), " ", gl.F2(gl.O2(sc6.M0(2131750066, null), -1, 0, new c7a(l7aVar, (byte) 4), null), true, gl.M(2.6666667f), gl.M(1.0f)))));
                    }
                }
                if (l7aVar.J1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = l7aVar.X1;
                g7a g7aVar = l7aVar.o2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            gl.u1(g7aVar);
                            l7aVar.dismiss();
                            e31 a1 = l7aVar.a1();
                            if (a1 != null && starGift2 != null && starGift2.limited_per_user) {
                                a1.R(starGift2.getDocument(), gl.T2(sc6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        gl.u1(g7aVar);
                        l7aVar.dismiss();
                        wza v = wza.v(l7aVar.T1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            rg7 a03 = rg7.a0(i10);
                            a03.a.c(new bf7(a03, arrayList2, i11, j2));
                            ep7.f(i10).k(235, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = l7aVar.b2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    gl.u1(g7aVar);
                    l7aVar.dismiss();
                }
                l7aVar.j2.setLoading(false);
                break;
        }
    }
}
