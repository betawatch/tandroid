// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bsb extends l99 {
    public boolean f3;
    public float g3;
    public final /* synthetic */ ftb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bsb(ftb ftbVar, Context context) {
        super(context, null);
        this.h3 = ftbVar;
    }

    @Override // l99
    public final boolean I0(View view) {
        bsb bsbVar = this.h3.w0;
        View G = bsbVar.G(view);
        na9 U = G == null ? null : bsbVar.U(G);
        return U == null || U.f != 2;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        na9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            ec2Var.getMessageObject();
            ImageReceiver avatarImage = ec2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = ec2Var.K2();
                ftb ftbVar = this.h3;
                if (K2 && (U = ftbVar.w0.U(view)) != null) {
                    if (ftbVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -gl.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = ec2Var.getTranslationX();
                int layoutHeight = ec2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = ftbVar.w0.getMeasuredHeight() - ftbVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (ec2Var.L2() && (r11 = ftbVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        na9 U2 = ftbVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - gl.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof ec2) || !((ec2) view2).L2()) {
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

    @Override // l99
    public final void n1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof ec2) && !((ec2) view).E2(f)) {
            return;
        }
        super.n1(view, f, f2, z);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h3.W0();
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ftb ftbVar = this.h3;
        if (action == 1) {
            if (!ftbVar.t0 && (ftbVar.D1 instanceof uyc) && ftbVar.N0[0].getVisibility() == 0) {
                ftbVar.j1(0, false, true);
            }
            ftbVar.t0 = false;
        }
        if (ftbVar.c2) {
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
            ftbVar.U1.a(motionEvent);
        }
        return this.f3 || super.onTouchEvent(motionEvent);
    }

    @Override // l99, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ftb ftbVar = this.h3;
        int i = 0;
        if (ftbVar.L0 != null) {
            int i2 = 0;
            while (true) {
                ayc[] aycVarArr = ftbVar.L0;
                if (i2 >= aycVarArr.length) {
                    break;
                }
                aycVarArr[i2].invalidate();
                i2++;
            }
        }
        if (ftbVar.M0 != null) {
            while (true) {
                ayc[] aycVarArr2 = ftbVar.M0;
                if (i >= aycVarArr2.length) {
                    break;
                }
                aycVarArr2[i].invalidate();
                i++;
            }
        }
        esb esbVar = ftbVar.F0;
        if (esbVar != null) {
            esbVar.invalidate();
        }
        esb esbVar2 = ftbVar.G0;
        if (esbVar2 != null) {
            esbVar2.invalidate();
        }
    }
}
