// default package

import android.content.Context;
import android.graphics.ColorFilter;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ry3 extends x04 {
    public final /* synthetic */ byte j0 = 0;
    public final /* synthetic */ FrameLayout k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry3(w34 w34Var, Context context, wue wueVar, boolean z, h14 h14Var, boolean z2) {
        super(context, wueVar, true, false, true, z, 0, h14Var, ave.u0(ave.p6, wueVar), z2);
        this.k0 = w34Var;
    }

    @Override // x04
    public final boolean d() {
        switch (this.j0) {
            case 1:
                return ((w34) this.k0).Y0;
            default:
                return super.d();
        }
    }

    @Override // x04
    public final void e() {
        switch (this.j0) {
            case 1:
                w34 w34Var = (w34) this.k0;
                ArrayList arrayList = w34Var.r1;
                if (arrayList.size() > 0 && ((szc) arrayList.get(0)).set != null && gg7.w1(w34Var.g1).e4.getLong("emoji_featured_hidden", 0L) != ((szc) arrayList.get(0)).set.id) {
                    zhf.h(zhf.w0);
                    break;
                }
                break;
        }
    }

    @Override // x04
    public final boolean g(o24 o24Var) {
        switch (this.j0) {
            case 1:
                return o24Var.f || ((w34) this.k0).t1.contains(Long.valueOf(o24Var.b.id));
            default:
                return super.g(o24Var);
        }
    }

    @Override // x04
    public final ColorFilter getEmojiColorFilter() {
        switch (this.j0) {
            case 1:
                return ((w34) this.k0).h2;
            default:
                return super.getEmojiColorFilter();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    @Override // x04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        int paddingTop;
        xy3 xy3Var;
        Integer num;
        int i2;
        l34 l34Var;
        byte b = this.j0;
        FrameLayout frameLayout = this.k0;
        int i3 = 0;
        int i4 = -1;
        switch (b) {
            case 0:
                uy3 uy3Var = (uy3) frameLayout;
                ky3 ky3Var = uy3Var.b;
                ty3 ty3Var = uy3Var.c;
                yy3 yy3Var = uy3Var.f;
                if (!this.d) {
                    if (yy3Var != null && (xy3Var = yy3Var.h) != null) {
                        if (xy3Var.getSelectedCategory() != null) {
                            int i5 = ky3.r3;
                            ky3Var.I1(0, 0);
                            yy3Var.h.R1(null);
                        }
                        yy3Var.h.P1();
                        yy3Var.b();
                    }
                    if (ty3Var != null) {
                        ty3Var.D(null);
                    }
                    while (true) {
                        if (i3 < ty3Var.H.size()) {
                            int keyAt = ty3Var.H.keyAt(i3);
                            if (ty3Var.H.valueAt(i3) == i) {
                                i4 = keyAt;
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (i4 >= 0) {
                        float f = uy3Var.n;
                        if (f >= 0.0f) {
                            paddingTop = ky3Var.getPaddingTop();
                        } else {
                            f = uy3Var.b();
                            uy3Var.n = f;
                            paddingTop = ky3Var.getPaddingTop();
                        }
                        int M = ((int) (f + paddingTop)) - pm.M(102.0f);
                        int i6 = ky3.r3;
                        ky3Var.I1(i4, M);
                    }
                    break;
                }
                break;
            default:
                w34 w34Var = (w34) frameLayout;
                ArrayList arrayList = w34Var.u1;
                l24 l24Var = w34Var.V;
                if (!w34Var.j0) {
                    z24 z24Var = w34Var.W;
                    if (z24Var != null) {
                        z24Var.E(null, true);
                    }
                    o14 o14Var = w34Var.c0;
                    if (o14Var != null && (l34Var = o14Var.r) != null) {
                        l34Var.R1(null);
                    }
                    if (i == 0) {
                        num = Integer.valueOf(w34Var.h0 ? 1 : 0);
                    } else {
                        i--;
                        num = null;
                    }
                    if (num == null) {
                        char[] cArr = pz3.a;
                        if (i < 8 && l24Var.s.indexOfKey(i) >= 0) {
                            num = Integer.valueOf(l24Var.s.get(i));
                        }
                    }
                    if (num == null) {
                        ArrayList<o24> emojipacks = w34Var.getEmojipacks();
                        char[] cArr2 = pz3.a;
                        int i7 = i - 8;
                        if (emojipacks != null && i7 >= 0 && i7 < emojipacks.size()) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList.size()) {
                                    if (((o24) arrayList.get(i8)).b.id == emojipacks.get(i7).b.id) {
                                        i4 = i8;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            SparseIntArray sparseIntArray = l24Var.s;
                            char[] cArr3 = pz3.a;
                            num = Integer.valueOf(sparseIntArray.get(i4 + 8));
                            i2 = pm.M(-9.0f);
                            if (num != null) {
                                w34Var.T.I0();
                                w34Var.U(num.intValue());
                                w34Var.D(num.intValue(), i2);
                                w34Var.j(0, null);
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
                w34 w34Var = (w34) this.k0;
                if (getTranslationY() != f) {
                    super.setTranslationY(f);
                    View view = w34Var.S;
                    if (view != null) {
                        view.setTranslationY(f);
                    }
                    w34Var.N.invalidate();
                    break;
                }
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry3(uy3 uy3Var, Context context, wue wueVar) {
        super(context, wueVar, false, false, false, true, 0, null, ave.u0(ave.p6, wueVar), false);
        this.k0 = uy3Var;
    }
}
