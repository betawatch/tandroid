// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qwe extends rb9 {
    public boolean i3;
    public float j3;
    public final /* synthetic */ kxe k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwe(kxe kxeVar, Context context) {
        super(context, null);
        this.k3 = kxeVar;
    }

    @Override // rb9
    public final boolean M0(View view) {
        qwe qweVar = this.k3.z0;
        View I = qweVar.I(view);
        rc9 W = I == null ? null : qweVar.W(I);
        if (W == null) {
            return true;
        }
        int i = W.f;
        na2 na2Var = na2.a;
        return i != 10;
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rc9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            hc2Var.getMessageObject();
            ImageReceiver avatarImage = hc2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean X2 = hc2Var.X2();
                kxe kxeVar = this.k3;
                if (X2 && (W = kxeVar.z0.W(view)) != null) {
                    if (kxeVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -pm.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = hc2Var.getTranslationX();
                int layoutHeight = hc2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = kxeVar.z0.getMeasuredHeight() - kxeVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (hc2Var.Y2() && (r10 = kxeVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        rc9 W2 = kxeVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - pm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof hc2) || !((hc2) view2).Y2()) {
                            top = top2;
                            break;
                        }
                        top = top2;
                    }
                }
                if (layoutHeight - pm.M(48.0f) < top) {
                    layoutHeight = pm.M(48.0f) + top;
                }
                if (translationX != 0.0f) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.P0 = layoutHeight - pm.M(44.0f);
                avatarImage.g(canvas);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k3.f1();
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        kxe kxeVar = this.k3;
        if (action == 1) {
            if (!kxeVar.w0 && (kxeVar.G1 instanceof g5g) && kxeVar.Q0[0].getVisibility() == 0) {
                kxeVar.t1(0, false, true);
            }
            kxeVar.w0 = false;
        }
        if (kxeVar.f2) {
            if (motionEvent.getAction() == 0) {
                this.j3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.i3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.i3 && Math.abs(this.j3 - motionEvent.getX()) > pm.e) {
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
            kxeVar.X1.a(motionEvent);
        }
        return this.i3 || super.onTouchEvent(motionEvent);
    }

    @Override // rb9
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof hc2) && !((hc2) view).Q2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override // rb9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        kxe kxeVar = this.k3;
        int i = 0;
        if (kxeVar.O0 != null) {
            int i2 = 0;
            while (true) {
                j4g[] j4gVarArr = kxeVar.O0;
                if (i2 >= j4gVarArr.length) {
                    break;
                }
                j4gVarArr[i2].invalidate();
                i2++;
            }
        }
        if (kxeVar.P0 != null) {
            while (true) {
                j4g[] j4gVarArr2 = kxeVar.P0;
                if (i >= j4gVarArr2.length) {
                    break;
                }
                j4gVarArr2[i].invalidate();
                i++;
            }
        }
        uwe uweVar = kxeVar.I0;
        if (uweVar != null) {
            uweVar.invalidate();
        }
        uwe uweVar2 = kxeVar.J0;
        if (uweVar2 != null) {
            uweVar2.invalidate();
        }
    }
}
