// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t8c extends un9 {
    public boolean i3;
    public float j3;
    public final /* synthetic */ y9c k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8c(y9c y9cVar, Context context) {
        super(context, null);
        this.k3 = y9cVar;
    }

    @Override // un9
    public final boolean M0(View view) {
        t8c t8cVar = this.k3.z0;
        View I = t8cVar.I(view);
        vo9 W = I == null ? null : t8cVar.W(I);
        if (W == null) {
            return true;
        }
        int i = W.f;
        ee2 ee2Var = ee2.a;
        return i != 10;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vo9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            dg2Var.getMessageObject();
            ImageReceiver avatarImage = dg2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean U2 = dg2Var.U2();
                y9c y9cVar = this.k3;
                if (U2 && (W = y9cVar.z0.W(view)) != null) {
                    if (y9cVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -cn.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = dg2Var.getTranslationX();
                int layoutHeight = dg2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = y9cVar.z0.getMeasuredHeight() - y9cVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (dg2Var.V2() && (r10 = y9cVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        vo9 W2 = y9cVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - cn.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof dg2) || !((dg2) view2).V2()) {
                            top = top2;
                            break;
                        }
                        top = top2;
                    }
                }
                if (layoutHeight - cn.M(48.0f) < top) {
                    layoutHeight = cn.M(48.0f) + top;
                }
                if (translationX != 0.0f) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.P0 = layoutHeight - cn.M(44.0f);
                avatarImage.g(canvas);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k3.f1();
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        y9c y9cVar = this.k3;
        if (action == 1) {
            if (!y9cVar.w0 && (y9cVar.G1 instanceof qid) && y9cVar.Q0[0].getVisibility() == 0) {
                y9cVar.s1(0, false, true);
            }
            y9cVar.w0 = false;
        }
        if (y9cVar.f2) {
            if (motionEvent.getAction() == 0) {
                this.j3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.i3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.i3 && Math.abs(this.j3 - motionEvent.getX()) > cn.e) {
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
            y9cVar.X1.a(motionEvent);
        }
        return this.i3 || super.onTouchEvent(motionEvent);
    }

    @Override // un9
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof dg2) && !((dg2) view).N2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override // un9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        y9c y9cVar = this.k3;
        int i = 0;
        if (y9cVar.O0 != null) {
            int i2 = 0;
            while (true) {
                thd[] thdVarArr = y9cVar.O0;
                if (i2 >= thdVarArr.length) {
                    break;
                }
                thdVarArr[i2].invalidate();
                i2++;
            }
        }
        if (y9cVar.P0 != null) {
            while (true) {
                thd[] thdVarArr2 = y9cVar.P0;
                if (i >= thdVarArr2.length) {
                    break;
                }
                thdVarArr2[i].invalidate();
                i++;
            }
        }
        x8c x8cVar = y9cVar.I0;
        if (x8cVar != null) {
            x8cVar.invalidate();
        }
        x8c x8cVar2 = y9cVar.J0;
        if (x8cVar2 != null) {
            x8cVar2.invalidate();
        }
    }
}
