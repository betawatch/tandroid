// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f2c extends bi9 {
    public boolean f3;
    public float g3;
    public final /* synthetic */ k3c h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2c(k3c k3cVar, Context context) {
        super(context, null);
        this.h3 = k3cVar;
    }

    @Override // bi9
    public final boolean M0(View view) {
        f2c f2cVar = this.h3.w0;
        View I = f2cVar.I(view);
        cj9 W = I == null ? null : f2cVar.W(I);
        if (W == null) {
            return true;
        }
        int i = W.f;
        ac2 ac2Var = ac2.a;
        return i != 10;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cj9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getMessageObject();
            ImageReceiver avatarImage = yd2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean U2 = yd2Var.U2();
                k3c k3cVar = this.h3;
                if (U2 && (W = k3cVar.w0.W(view)) != null) {
                    if (k3cVar.w0.N(W.b() - 1) != null) {
                        avatarImage.M0 = -bm.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = yd2Var.getTranslationX();
                int layoutHeight = yd2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = k3cVar.w0.getMeasuredHeight() - k3cVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (yd2Var.V2() && (r10 = k3cVar.w0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        cj9 W2 = k3cVar.w0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - bm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof yd2) || !((yd2) view2).V2()) {
                            top = top2;
                            break;
                        }
                        top = top2;
                    }
                }
                if (layoutHeight - bm.M(48.0f) < top) {
                    layoutHeight = bm.M(48.0f) + top;
                }
                if (translationX != 0.0f) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - bm.M(44.0f);
                avatarImage.g(canvas);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h3.Y0();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        k3c k3cVar = this.h3;
        if (action == 1) {
            if (!k3cVar.t0 && (k3cVar.D1 instanceof kad) && k3cVar.N0[0].getVisibility() == 0) {
                k3cVar.l1(0, false, true);
            }
            k3cVar.t0 = false;
        }
        if (k3cVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.g3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.f3 && Math.abs(this.g3 - motionEvent.getX()) > bm.e) {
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
            k3cVar.U1.a(motionEvent);
        }
        return this.f3 || super.onTouchEvent(motionEvent);
    }

    @Override // bi9
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof yd2) && !((yd2) view).N2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override // bi9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        k3c k3cVar = this.h3;
        int i = 0;
        if (k3cVar.L0 != null) {
            int i2 = 0;
            while (true) {
                n9d[] n9dVarArr = k3cVar.L0;
                if (i2 >= n9dVarArr.length) {
                    break;
                }
                n9dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (k3cVar.M0 != null) {
            while (true) {
                n9d[] n9dVarArr2 = k3cVar.M0;
                if (i >= n9dVarArr2.length) {
                    break;
                }
                n9dVarArr2[i].invalidate();
                i++;
            }
        }
        j2c j2cVar = k3cVar.F0;
        if (j2cVar != null) {
            j2cVar.invalidate();
        }
        j2c j2cVar2 = k3cVar.G0;
        if (j2cVar2 != null) {
            j2cVar2.invalidate();
        }
    }
}
