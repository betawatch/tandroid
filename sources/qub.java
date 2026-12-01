// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qub extends ub9 {
    public boolean f3;
    public float g3;
    public final /* synthetic */ uvb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qub(uvb uvbVar, Context context) {
        super(context, null);
        this.h3 = uvbVar;
    }

    @Override // ub9
    public final boolean J0(View view) {
        qub qubVar = this.h3.w0;
        View G = qubVar.G(view);
        zc9 U = G == null ? null : qubVar.U(G);
        return U == null || U.f != 2;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zc9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            yc2Var.getMessageObject();
            ImageReceiver avatarImage = yc2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = yc2Var.K2();
                uvb uvbVar = this.h3;
                if (K2 && (U = uvbVar.w0.U(view)) != null) {
                    if (uvbVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -gl.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = yc2Var.getTranslationX();
                int layoutHeight = yc2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = uvbVar.w0.getMeasuredHeight() - uvbVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (yc2Var.L2() && (r11 = uvbVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        zc9 U2 = uvbVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - gl.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof yc2) || !((yc2) view2).L2()) {
                            top = top2;
                            break;
                        }
                        top = top2;
                    }
                }
                if (layoutHeight - gl.M(48.0f) < top) {
                    layoutHeight = gl.M(48.0f) + top;
                }
                if (translationX != 0.0f) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - gl.M(44.0f);
                avatarImage.h(canvas, null);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h3.X0();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        uvb uvbVar = this.h3;
        if (action == 1) {
            if (!uvbVar.t0 && (uvbVar.D1 instanceof p1d) && uvbVar.N0[0].getVisibility() == 0) {
                uvbVar.k1(0, false, true);
            }
            uvbVar.t0 = false;
        }
        if (uvbVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.g3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.f3 && Math.abs(this.g3 - motionEvent.getX()) > gl.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.f3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.f3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            uvbVar.U1.a(motionEvent);
        }
        return this.f3 || super.onTouchEvent(motionEvent);
    }

    @Override // ub9
    public final void q1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof yc2) && !((yc2) view).E2(f)) {
            return;
        }
        super.q1(view, f, f2, z);
    }

    @Override // ub9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        uvb uvbVar = this.h3;
        int i = 0;
        if (uvbVar.L0 != null) {
            int i2 = 0;
            while (true) {
                w0d[] w0dVarArr = uvbVar.L0;
                if (i2 >= w0dVarArr.length) {
                    break;
                }
                w0dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (uvbVar.M0 != null) {
            while (true) {
                w0d[] w0dVarArr2 = uvbVar.M0;
                if (i >= w0dVarArr2.length) {
                    break;
                }
                w0dVarArr2[i].invalidate();
                i++;
            }
        }
        tub tubVar = uvbVar.F0;
        if (tubVar != null) {
            tubVar.invalidate();
        }
        tub tubVar2 = uvbVar.G0;
        if (tubVar2 != null) {
            tubVar2.invalidate();
        }
    }
}
