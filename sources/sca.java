// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sca implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dda b;

    public /* synthetic */ sca(dda ddaVar, byte b) {
        this.a = b;
        this.b = ddaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // w7f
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
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o35 o35Var = ddaVar.Y1;
                FrameLayout frameLayout = ddaVar.j2;
                boolean z2 = ddaVar.U1;
                boolean z3 = ddaVar.V1;
                TL_stars.StarGift starGift = ddaVar.W1;
                String str = ddaVar.Z1;
                boolean z4 = ddaVar.R1;
                int i4 = ddaVar.S1;
                gj7 w1 = gj7.w1(i4);
                long j = ddaVar.T1;
                long Q1 = w1.Q1(j);
                arrayList.add(d3f.j(-1, ddaVar.b2));
                if (Q1 <= 0) {
                    z = 0;
                    arrayList.add(d3f.j(-2, ddaVar.n2));
                    arrayList.add(d3f.F(nm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(d3f.D(-5, null));
                    } else {
                        arrayList.add(d3f.D(-3, null));
                        int i5 = z4 ? 2131749720 : 2131749744;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        d3f i6 = d3f.i(2, s7b.j1(z, ki6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(ddaVar.l2);
                        arrayList.add(i6);
                        if (z3) {
                            I2 = ki6.a0(null, null, j < 0 ? 2131749971 : 2131749970, str);
                        } else if (z2) {
                            I2 = ki6.a0(null, null, j < 0 ? 2131749739 : 2131749723, str);
                        } else {
                            if (z4) {
                                a02 = ki6.M0(2131749719, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = ki6.a0(null, null, j >= 0 ? 2131749722 : 2131749738, str);
                            }
                            I2 = nm.I2(nm.S2(a02, -1, i3, new uca(ddaVar, (byte) 2), null), true);
                        }
                        d3f D = d3f.D(-5, I2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    d3f i7 = d3f.i(1, ki6.M0(z4 ? 2131750063 : 2131750068, null));
                    i7.N(ddaVar.k2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750062;
                    } else if (j < 0) {
                        i2 = 2131750067;
                    } else {
                        i = 0;
                        a0 = ki6.a0(null, null, 2131750064, str);
                        arrayList.add(d3f.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder I22 = nm.I2(nm.S2(ki6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new uca(ddaVar, (byte) 3), null), true);
                            arrayList.add(d3f.j(-43, frameLayout));
                            arrayList.add(d3f.D(-44, I22));
                        }
                    }
                    a0 = ki6.M0(i2, null);
                    i = 0;
                    arrayList.add(d3f.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (Q1 <= 0) {
                        arrayList.add(d3f.D(-3, ki6.a0(null, null, 2131749996, str)));
                    }
                    if (o35Var != null && o35Var.c != null) {
                        d3f i9 = d3f.i(3, s7b.j1(false, ki6.a0(null, null, 2131749995, Integer.valueOf((int) o35Var.g())), 0.78f, null));
                        i9.N(ddaVar.m2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.E(o5b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(d3f.D(-7, TextUtils.concat(s7b.j1(false, ki6.V(null, null, 2131749994, spannableStringBuilder), 0.66f, null), " ", nm.J2(nm.S2(ki6.M0(2131749993, null), -1, 0, new uca(ddaVar, (byte) 4), null), true, nm.M(2.6666667f), nm.M(1.0f)))));
                    }
                }
                if (ddaVar.I1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = ddaVar.W1;
                yca ycaVar = ddaVar.n2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            nm.x1(ycaVar);
                            ddaVar.dismiss();
                            u41 V0 = ddaVar.V0();
                            if (V0 != null && starGift2 != null && starGift2.limited_per_user) {
                                V0.R(starGift2.getDocument(), nm.X2(ki6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        nm.x1(ycaVar);
                        ddaVar.dismiss();
                        o5b v = o5b.v(ddaVar.S1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            xl7 b0 = xl7.b0(i10);
                            b0.a.b(new kk7(b0, arrayList2, i11, j2));
                            yv7.f(i10).k(239, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = ddaVar.a2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    nm.x1(ycaVar);
                    ddaVar.dismiss();
                }
                ddaVar.i2.setLoading(false);
                break;
        }
    }
}
