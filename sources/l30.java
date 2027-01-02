// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l30 extends a89 {
    public final /* synthetic */ byte i3 = 0;
    public boolean j3;
    public final /* synthetic */ KeyEvent.Callback k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l30(v68 v68Var, Context context, ave aveVar, int i) {
        super(context, aveVar);
        this.k3 = v68Var;
        this.j3 = i;
    }

    @Override // a89
    public final boolean L0(float f) {
        switch (this.i3) {
            case 0:
                d40 d40Var = (d40) this.k3;
                return f < d40Var.w1.getY() - ((float) d40Var.q1.getTop());
            default:
                return super.L0(f);
        }
    }

    @Override // a89
    public final Integer d1(int i) {
        switch (this.i3) {
            case 1:
                v68 v68Var = (v68) this.k3;
                if ((i >= v68Var.f0 && i < v68Var.g0) || (i >= v68Var.h0 && i < v68Var.i0)) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.d1(i);
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                super.dispatchDraw(canvas);
                v68 v68Var = (v68) this.k3;
                c78 c78Var = v68Var.I;
                if (v68Var.K && c78Var != null && v68Var.J != null) {
                    int save = canvas.save();
                    canvas.translate(c78Var.getLeft() + v68Var.J.getLeft(), v68Var.J.getTop());
                    c78Var.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        KeyEvent.Callback callback = this.k3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                d40 d40Var = (d40) callback;
                int i5 = d40Var.k2;
                if (i5 != -1 && !d40Var.l1.r0) {
                    this.j3 = true;
                    d40Var.r1.g1(i5, d40Var.l2 - d40Var.q1.getPaddingTop());
                    super.onLayout(false, i, i2, i3, i4);
                    this.j3 = false;
                    d40Var.k2 = -1;
                    break;
                } else if (d40Var.j2) {
                    d40Var.j2 = false;
                    this.j3 = true;
                    if (d40Var.I0(true)) {
                        super.onLayout(false, i, i2, i3, i4);
                    }
                    this.j3 = false;
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                v68 v68Var = (v68) callback;
                v68Var.h();
                if (v68Var.O == null) {
                    boolean z2 = this.j3;
                    d78 d78Var = v68Var.t0;
                    eva evaVar = z2 ? d78Var.c : d78Var.b;
                    if (evaVar != null && v68Var.b()) {
                        evaVar.a();
                        break;
                    }
                } else if (v68Var.N != null && v68Var.b()) {
                    v68Var.N.r(false);
                    break;
                }
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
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
    public l30(d40 d40Var, Activity activity) {
        super(activity, null);
        this.k3 = d40Var;
    }
}
