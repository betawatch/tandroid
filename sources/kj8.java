// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kj8 extends ed1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj8(PhotoViewer photoViewer, Context context, z zVar, hva hvaVar, FrameLayout frameLayout, iwb iwbVar, bn0 bn0Var, th8 th8Var) {
        super(context, zVar, hvaVar, frameLayout, iwbVar, bn0Var, th8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // ed1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.u1.v2();
    }

    @Override // ed1
    public final void B() {
        z();
        lj8 lj8Var = this.u1.W1;
        if (lj8Var != null) {
            lj8Var.z();
        }
    }

    @Override // ed1
    public final boolean G() {
        dl8 dl8Var = this.u1.d;
        return dl8Var != null && dl8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.u1;
        dl8 dl8Var = photoViewer.d;
        D(dl8Var != null && dl8Var.l() && (photoViewer.V1.M.c() || !(photoViewer.s1 || TextUtils.isEmpty(photoViewer.d0().getText()))), true);
    }

    @Override // ad1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        e41 e41Var = photoViewer.t7;
        if (e41Var == null || e41.x != e41Var) {
            return photoViewer.c2(photoViewer.f0);
        }
        return false;
    }

    @Override // ad1
    public final void h(fn0 fn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.t1.rewind();
        this.t1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t1);
        PhotoViewer photoViewer = this.u1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.Y1.getX()) + f2, ((-getY()) - photoViewer.Y1.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        int r1 = nwb.r1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int r12 = nwb.r1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, fn0Var, r1, r12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (bna.Y && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // ad1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // ed1, ad1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // ed1, ad1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.u1;
        e7 e7Var = photoViewer.f1;
        float f2 = 1.0f - f;
        e7Var.setAlpha((e7Var.getTag() != null ? 1 : 0) * f2);
        of6 of6Var = photoViewer.g1;
        of6Var.setAlpha((of6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.Y7;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // ad1
    public final void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        kw1 kw1Var = photoViewer.k4;
        wc1 wc1Var = this.N;
        if (kw1Var != null) {
            wc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            wc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // ed1, ad1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.u1;
        super.x(i - photoViewer.t2.bottom);
        e41 e41Var = e41.x;
        if (e41Var != null) {
            e41Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.S0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.Q0.getHeight())).setDuration(250L).setInterpolator(kb.w).start();
        }
        ViewPropertyAnimator animate = photoViewer.G.animate();
        if (photoViewer.K) {
            ed1 d0 = photoViewer.d0();
            lj8 lj8Var = photoViewer.W1;
            if (d0 != lj8Var || !lj8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        ed1 d02 = photoViewer.d0();
                        lj8 lj8Var2 = photoViewer.W1;
                        if (d02 != lj8Var2 || !lj8Var2.M.c()) {
                            z = true;
                        }
                    }
                    photoViewer.z2(z);
                    return;
                }
                return;
            }
        }
        f = 0.0f;
        animate.alpha(f).start();
        if (photoViewer.Q0.getVisibility() != 0) {
        }
    }

    @Override // ad1
    public final void y() {
        wc1 wc1Var = this.N;
        if (wc1Var != null) {
            wc1Var.setTranslationY(((-getEditTextHeight()) - bm.M(14.0f)) - this.M.l);
        }
    }
}
