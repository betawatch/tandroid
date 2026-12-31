// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fr1 extends o82 {
    public final /* synthetic */ byte E0 = 1;
    public final /* synthetic */ e F0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(da7 da7Var, Context context) {
        super(context, null, false, null);
        this.F0 = da7Var;
    }

    @Override // o82
    public final boolean a() {
        boolean z;
        switch (this.E0) {
            case 0:
                wu1 wu1Var = (wu1) this.F0;
                if (!wu1Var.yb && !wu1Var.isInPreviewMode()) {
                    z = ((e) wu1Var).inBubbleMode;
                    if (!z && wu1Var.o0 != null && !wu1Var.L3 && ((!wu1Var.u8() || wu1Var.B4) && !iif.B(wu1Var.f))) {
                        return true;
                    }
                }
                return false;
            default:
                return super.a();
        }
    }

    @Override // o82
    public final boolean d() {
        switch (this.E0) {
            case 0:
                wu1 wu1Var = (wu1) this.F0;
                s8d s8dVar = wu1Var.f;
                if (s8dVar != null && s8dVar.linked_community_id != 0) {
                    wu1Var.showDialog(new fp2(wu1Var, wu1Var.f.linked_community_id, null, null));
                    return true;
                }
                iqb iqbVar = wu1Var.e;
                if (iqbVar == null || iqbVar.linked_community_id == 0) {
                    return false;
                }
                wu1Var.showDialog(new fp2(wu1Var, wu1Var.e.linked_community_id, null, null));
                return true;
            default:
                return super.d();
        }
    }

    @Override // o82, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.E0) {
            case 1:
                super.dispatchDraw(canvas);
                da7 da7Var = (da7) this.F0;
                da7Var.a0.g0(da7Var.f0.getAvatarImageView().getX(), da7Var.f0.getAvatarImageView().getY(), da7Var.f0.getAvatarImageView().getWidth(), da7Var.f0.getAvatarImageView().getHeight());
                if (da7Var.c0) {
                    canvas.save();
                    canvas.scale(0.9f, 0.9f, da7Var.a0.q(), da7Var.a0.r());
                    da7Var.a0.g(canvas);
                    canvas.restore();
                }
                if (da7Var.b0) {
                    int q = (int) (da7Var.a0.q() - (ave.R0.getIntrinsicWidth() / 2));
                    int r = (int) (da7Var.a0.r() - (ave.R0.getIntrinsicHeight() / 2));
                    Drawable drawable = ave.R0;
                    drawable.setBounds(q, r, drawable.getIntrinsicWidth() + q, ave.R0.getIntrinsicHeight() + r);
                    ave.R0.draw(canvas);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // o82
    public final void f() {
        switch (this.E0) {
            case 0:
                wu1 wu1Var = (wu1) this.F0;
                wu1Var.Ma(wu1Var.t8() ? "" : null);
                break;
        }
    }

    @Override // o82
    public final boolean o() {
        switch (this.E0) {
            case 0:
                return ((wu1) this.F0).k4 == 3;
            default:
                return super.o();
        }
    }

    @Override // o82, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.E0) {
            case 1:
                super.onAttachedToWindow();
                ((da7) this.F0).a0.H();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // o82, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.E0) {
            case 1:
                super.onDetachedFromWindow();
                ((da7) this.F0).a0.J();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(wu1 wu1Var, Context context, wu1 wu1Var2, boolean z, wue wueVar) {
        super(context, wu1Var2, z, wueVar);
        this.F0 = wu1Var;
    }
}
