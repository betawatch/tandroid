// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.KeyEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m30 extends rb9 {
    public final /* synthetic */ byte i3 = 0;
    public boolean j3;
    public final /* synthetic */ KeyEvent.Callback k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m30(o98 o98Var, Context context, wue wueVar, int i) {
        super(context, wueVar);
        this.k3 = o98Var;
        this.j3 = i;
    }

    @Override // rb9
    public final boolean L0(float f) {
        switch (this.i3) {
            case 0:
                e40 e40Var = (e40) this.k3;
                return f < e40Var.w1.getY() - ((float) e40Var.q1.getTop());
            default:
                return super.L0(f);
        }
    }

    @Override // rb9
    public final Integer d1(int i) {
        switch (this.i3) {
            case 1:
                o98 o98Var = (o98) this.k3;
                if ((i >= o98Var.f0 && i < o98Var.g0) || (i >= o98Var.h0 && i < o98Var.i0)) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.d1(i);
    }

    @Override // rb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                super.dispatchDraw(canvas);
                o98 o98Var = (o98) this.k3;
                v98 v98Var = o98Var.I;
                if (o98Var.K && v98Var != null && o98Var.J != null) {
                    int save = canvas.save();
                    canvas.translate(v98Var.getLeft() + o98Var.J.getLeft(), o98Var.J.getTop());
                    v98Var.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        KeyEvent.Callback callback = this.k3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                e40 e40Var = (e40) callback;
                int i5 = e40Var.k2;
                if (i5 != -1 && !e40Var.l1.r0) {
                    this.j3 = true;
                    e40Var.r1.g1(i5, e40Var.l2 - e40Var.q1.getPaddingTop());
                    super.onLayout(false, i, i2, i3, i4);
                    this.j3 = false;
                    e40Var.k2 = -1;
                    break;
                } else if (e40Var.j2) {
                    e40Var.j2 = false;
                    this.j3 = true;
                    if (e40Var.I0(true)) {
                        super.onLayout(false, i, i2, i3, i4);
                    }
                    this.j3 = false;
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                o98 o98Var = (o98) callback;
                o98Var.h();
                if (o98Var.O == null) {
                    boolean z2 = this.j3;
                    w98 w98Var = o98Var.t0;
                    c0b c0bVar = z2 ? w98Var.c : w98Var.b;
                    if (c0bVar != null && o98Var.b()) {
                        c0bVar.a();
                        break;
                    }
                } else if (o98Var.N != null && o98Var.b()) {
                    o98Var.N.r(false);
                    break;
                }
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!this.j3) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(e40 e40Var, Activity activity) {
        super(activity, null);
        this.k3 = e40Var;
    }
}
