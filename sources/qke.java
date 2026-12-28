// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qke extends kf9 {
    public boolean i3;
    public float j3;
    public final /* synthetic */ ple k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qke(ple pleVar, Context context) {
        super(context, null);
        this.k3 = pleVar;
    }

    @Override // kf9
    public final boolean M0(View view) {
        qke qkeVar = this.k3.z0;
        View I = qkeVar.I(view);
        kg9 W = I == null ? null : qkeVar.W(I);
        if (W == null) {
            return true;
        }
        int i = W.f;
        ub2 ub2Var = ub2.a;
        return i != 10;
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kg9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof od2) {
            od2 od2Var = (od2) view;
            od2Var.getMessageObject();
            ImageReceiver avatarImage = od2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean V2 = od2Var.V2();
                ple pleVar = this.k3;
                if (V2 && (W = pleVar.z0.W(view)) != null) {
                    if (pleVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -nm.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = od2Var.getTranslationX();
                int layoutHeight = od2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = pleVar.z0.getMeasuredHeight() - pleVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (od2Var.W2() && (r10 = pleVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        kg9 W2 = pleVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - nm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof od2) || !((od2) view2).W2()) {
                            top = top2;
                            break;
                        }
                        top = top2;
                    }
                }
                if (layoutHeight - nm.M(48.0f) < top) {
                    layoutHeight = nm.M(48.0f) + top;
                }
                if (translationX != 0.0f) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.P0 = layoutHeight - nm.M(44.0f);
                avatarImage.g(canvas);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k3.f1();
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ple pleVar = this.k3;
        if (action == 1) {
            if (!pleVar.w0 && (pleVar.G1 instanceof qtf) && pleVar.Q0[0].getVisibility() == 0) {
                pleVar.s1(0, false, true);
            }
            pleVar.w0 = false;
        }
        if (pleVar.f2) {
            if (motionEvent.getAction() == 0) {
                this.j3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.i3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.i3 && Math.abs(this.j3 - motionEvent.getX()) > nm.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.i3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.i3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            pleVar.X1.a(motionEvent);
        }
        return this.i3 || super.onTouchEvent(motionEvent);
    }

    @Override // kf9
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof od2) && !((od2) view).O2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override // kf9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ple pleVar = this.k3;
        int i = 0;
        if (pleVar.O0 != null) {
            int i2 = 0;
            while (true) {
                vsf[] vsfVarArr = pleVar.O0;
                if (i2 >= vsfVarArr.length) {
                    break;
                }
                vsfVarArr[i2].invalidate();
                i2++;
            }
        }
        if (pleVar.P0 != null) {
            while (true) {
                vsf[] vsfVarArr2 = pleVar.P0;
                if (i >= vsfVarArr2.length) {
                    break;
                }
                vsfVarArr2[i].invalidate();
                i++;
            }
        }
        uke ukeVar = pleVar.I0;
        if (ukeVar != null) {
            ukeVar.invalidate();
        }
        uke ukeVar2 = pleVar.J0;
        if (ukeVar2 != null) {
            ukeVar2.invalidate();
        }
    }
}
