// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oub extends tb9 {
    public boolean f3;
    public float g3;
    public final /* synthetic */ svb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oub(svb svbVar, Context context) {
        super(context, null);
        this.h3 = svbVar;
    }

    @Override // tb9
    public final boolean J0(View view) {
        oub oubVar = this.h3.w0;
        View G = oubVar.G(view);
        yc9 U = G == null ? null : oubVar.U(G);
        return U == null || U.f != 2;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yc9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            yc2Var.getMessageObject();
            ImageReceiver avatarImage = yc2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = yc2Var.K2();
                svb svbVar = this.h3;
                if (K2 && (U = svbVar.w0.U(view)) != null) {
                    if (svbVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -gl.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = yc2Var.getTranslationX();
                int layoutHeight = yc2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = svbVar.w0.getMeasuredHeight() - svbVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (yc2Var.L2() && (r11 = svbVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        yc9 U2 = svbVar.w0.L(U2.b() + 1);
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

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h3.W0();
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        svb svbVar = this.h3;
        if (action == 1) {
            if (!svbVar.t0 && (svbVar.D1 instanceof o1d) && svbVar.N0[0].getVisibility() == 0) {
                svbVar.j1(0, false, true);
            }
            svbVar.t0 = false;
        }
        if (svbVar.c2) {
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
            svbVar.U1.a(motionEvent);
        }
        return this.f3 || super.onTouchEvent(motionEvent);
    }

    @Override // tb9
    public final void q1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof yc2) && !((yc2) view).E2(f)) {
            return;
        }
        super.q1(view, f, f2, z);
    }

    @Override // tb9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        svb svbVar = this.h3;
        int i = 0;
        if (svbVar.L0 != null) {
            int i2 = 0;
            while (true) {
                v0d[] v0dVarArr = svbVar.L0;
                if (i2 >= v0dVarArr.length) {
                    break;
                }
                v0dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (svbVar.M0 != null) {
            while (true) {
                v0d[] v0dVarArr2 = svbVar.M0;
                if (i >= v0dVarArr2.length) {
                    break;
                }
                v0dVarArr2[i].invalidate();
                i++;
            }
        }
        rub rubVar = svbVar.F0;
        if (rubVar != null) {
            rubVar.invalidate();
        }
        rub rubVar2 = svbVar.G0;
        if (rubVar2 != null) {
            rubVar2.invalidate();
        }
    }
}
