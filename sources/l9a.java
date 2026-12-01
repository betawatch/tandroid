// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l9a implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9a b;

    public /* synthetic */ l9a(w9a w9aVar, byte b) {
        this.a = b;
        this.b = w9aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // ohc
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
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                dz4 dz4Var = w9aVar.V1;
                FrameLayout frameLayout = w9aVar.g2;
                boolean z2 = w9aVar.R1;
                boolean z3 = w9aVar.S1;
                TL_stars.StarGift starGift = w9aVar.T1;
                String str = w9aVar.W1;
                boolean z4 = w9aVar.O1;
                int i4 = w9aVar.P1;
                fg7 s1 = fg7.s1(i4);
                long j = w9aVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(hdc.j(-1, w9aVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(hdc.j(-2, w9aVar.k2));
                    arrayList.add(hdc.E(gl.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(hdc.C(-5, null));
                    } else {
                        arrayList.add(hdc.C(-3, null));
                        int i5 = z4 ? 2131749792 : 2131749816;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        hdc i6 = hdc.i(2, m4b.b1(z, ue6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.M(w9aVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            E2 = ue6.a0(null, null, j < 0 ? 2131750044 : 2131750043, str);
                        } else if (z2) {
                            E2 = ue6.a0(null, null, j < 0 ? 2131749811 : 2131749795, str);
                        } else {
                            if (z4) {
                                a02 = ue6.M0(2131749791, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = ue6.a0(null, null, j >= 0 ? 2131749794 : 2131749810, str);
                            }
                            E2 = gl.E2(gl.O2(a02, -1, i3, new n9a(w9aVar, (byte) 2), null), true);
                        }
                        hdc C = hdc.C(-5, E2);
                        C.g = (z2 || z3) ? false : true;
                        arrayList.add(C);
                    }
                    hdc i7 = hdc.i(1, ue6.M0(z4 ? 2131750136 : 2131750141, null));
                    i7.M(w9aVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750135;
                    } else if (j < 0) {
                        i2 = 2131750140;
                    } else {
                        i = 0;
                        a0 = ue6.a0(null, null, 2131750137, str);
                        arrayList.add(hdc.C(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder E22 = gl.E2(gl.O2(ue6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new n9a(w9aVar, (byte) 3), null), true);
                            arrayList.add(hdc.j(-43, frameLayout));
                            arrayList.add(hdc.C(-44, E22));
                        }
                    }
                    a0 = ue6.M0(i2, null);
                    i = 0;
                    arrayList.add(hdc.C(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(hdc.C(-3, ue6.a0(null, null, 2131750069, str)));
                    }
                    if (dz4Var != null && (dz4Var.c != null || dz4Var.d != null)) {
                        hdc i9 = hdc.i(3, m4b.b1(false, ue6.a0(null, null, 2131750068, Integer.valueOf((int) dz4Var.g())), 0.78f, null));
                        i9.M(w9aVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.E(j2b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new edc(gl.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(hdc.C(-7, TextUtils.concat(m4b.b1(false, ue6.V(null, null, 2131750067, spannableStringBuilder), 0.66f, null), " ", gl.F2(gl.O2(ue6.M0(2131750066, null), -1, 0, new n9a(w9aVar, (byte) 4), null), true, gl.M(2.6666667f), gl.M(1.0f)))));
                    }
                }
                if (w9aVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = w9aVar.T1;
                r9a r9aVar = w9aVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            gl.u1(r9aVar);
                            w9aVar.dismiss();
                            p31 U0 = w9aVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), gl.T2(ue6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        gl.u1(r9aVar);
                        w9aVar.dismiss();
                        j2b v = j2b.v(w9aVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            vi7 a03 = vi7.a0(i10);
                            a03.a.c(new gh7(a03, arrayList2, i11, j2));
                            or7.f(i10).k(or7.J3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = w9aVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    gl.u1(r9aVar);
                    w9aVar.dismiss();
                }
                w9aVar.f2.setLoading(false);
                break;
        }
    }
}
