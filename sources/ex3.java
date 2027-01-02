// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ex3 extends hz3 {
    public final /* synthetic */ byte j0 = 1;
    public final /* synthetic */ FrameLayout k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex3(d24 d24Var, Context context, ave aveVar, boolean z, rz3 rz3Var, boolean z2) {
        super(context, aveVar, true, false, true, z, 0, rz3Var, eve.u0(eve.p6, aveVar), z2);
        this.k0 = d24Var;
    }

    @Override // hz3
    public final boolean d() {
        switch (this.j0) {
            case 1:
                return ((d24) this.k0).Y0;
            default:
                return super.d();
        }
    }

    @Override // hz3
    public final void e() {
        switch (this.j0) {
            case 1:
                d24 d24Var = (d24) this.k0;
                ArrayList arrayList = d24Var.r1;
                if (arrayList.size() > 0 && ((vzc) arrayList.get(0)).set != null && rd7.w1(d24Var.g1).e4.getLong("emoji_featured_hidden", 0L) != ((vzc) arrayList.get(0)).set.id) {
                    yhf.h(yhf.w0);
                    break;
                }
                break;
        }
    }

    @Override // hz3
    public final boolean g(x04 x04Var) {
        switch (this.j0) {
            case 1:
                return x04Var.f || ((d24) this.k0).t1.contains(Long.valueOf(x04Var.b.id));
            default:
                return super.g(x04Var);
        }
    }

    @Override // hz3
    public final ColorFilter getEmojiColorFilter() {
        switch (this.j0) {
            case 1:
                return ((d24) this.k0).h2;
            default:
                return super.getEmojiColorFilter();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    @Override // hz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        int paddingTop;
        kx3 kx3Var;
        Integer num;
        int i2;
        s14 s14Var;
        byte b = this.j0;
        FrameLayout frameLayout = this.k0;
        int i3 = 0;
        int i4 = -1;
        switch (b) {
            case 0:
                hx3 hx3Var = (hx3) frameLayout;
                xw3 xw3Var = hx3Var.b;
                gx3 gx3Var = hx3Var.c;
                lx3 lx3Var = hx3Var.f;
                if (!this.d) {
                    if (lx3Var != null && (kx3Var = lx3Var.h) != null) {
                        if (kx3Var.getSelectedCategory() != null) {
                            int i5 = xw3.r3;
                            xw3Var.I1(0, 0);
                            lx3Var.h.R1(null);
                        }
                        lx3Var.h.P1();
                        lx3Var.b();
                    }
                    if (gx3Var != null) {
                        gx3Var.D(null);
                    }
                    while (true) {
                        if (i3 < gx3Var.H.size()) {
                            int keyAt = gx3Var.H.keyAt(i3);
                            if (gx3Var.H.valueAt(i3) == i) {
                                i4 = keyAt;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (i4 >= 0) {
                        float f = hx3Var.n;
                        if (f >= 0.0f) {
                            paddingTop = xw3Var.getPaddingTop();
                        } else {
                            f = hx3Var.b();
                            hx3Var.n = f;
                            paddingTop = xw3Var.getPaddingTop();
                        }
                        int M = ((int) (f + paddingTop)) - pm.M(102.0f);
                        int i6 = xw3.r3;
                        xw3Var.I1(i4, M);
                    }
                    break;
                }
                break;
            default:
                d24 d24Var = (d24) frameLayout;
                ArrayList arrayList = d24Var.u1;
                u04 u04Var = d24Var.V;
                if (!d24Var.j0) {
                    h14 h14Var = d24Var.W;
                    if (h14Var != null) {
                        h14Var.E(null, true);
                    }
                    yz3 yz3Var = d24Var.c0;
                    if (yz3Var != null && (s14Var = yz3Var.r) != null) {
                        s14Var.R1(null);
                    }
                    if (i == 0) {
                        num = Integer.valueOf(d24Var.h0 ? 1 : 0);
                    } else {
                        i--;
                        num = null;
                    }
                    if (num == null) {
                        char[] cArr = cy3.a;
                        if (i < 8 && u04Var.s.indexOfKey(i) >= 0) {
                            num = Integer.valueOf(u04Var.s.get(i));
                        }
                    }
                    if (num == null) {
                        ArrayList<x04> emojipacks = d24Var.getEmojipacks();
                        char[] cArr2 = cy3.a;
                        int i7 = i - 8;
                        if (emojipacks != null && i7 >= 0 && i7 < emojipacks.size()) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList.size()) {
                                    if (((x04) arrayList.get(i8)).b.id == emojipacks.get(i7).b.id) {
                                        i4 = i8;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            SparseIntArray sparseIntArray = u04Var.s;
                            char[] cArr3 = cy3.a;
                            num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                            i2 = pm.M(-9.0f);
                            if (num != null) {
                                d24Var.T.I0();
                                d24Var.U(num.intValue());
                                d24Var.D(num.intValue(), i2);
                                d24Var.j(0, null);
                            }
                            break;
                        }
                    }
                    i2 = 0;
                    if (num != null) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.j0) {
            case 1:
                d24 d24Var = (d24) this.k0;
                if (getTranslationY() != f) {
                    super.setTranslationY(f);
                    View view = d24Var.S;
                    if (view != null) {
                        view.setTranslationY(f);
                    }
                    d24Var.N.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex3(hx3 hx3Var, Context context, ave aveVar) {
        super(context, aveVar, false, false, false, true, 0, null, eve.u0(eve.p6, aveVar), false);
        this.k0 = hx3Var;
    }
}
