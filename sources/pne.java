// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pne extends ch9 {
    public boolean i3;
    public float j3;
    public final /* synthetic */ ooe k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pne(ooe ooeVar, Context context) {
        super(context, null);
        this.k3 = ooeVar;
    }

    @Override // ch9
    public final boolean M0(View view) {
        pne pneVar = this.k3.z0;
        View I = pneVar.I(view);
        ci9 W = I == null ? null : pneVar.W(I);
        if (W == null) {
            return true;
        }
        int i = W.f;
        vb2 vb2Var = vb2.a;
        return i != 10;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ci9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            pd2Var.getMessageObject();
            ImageReceiver avatarImage = pd2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean X2 = pd2Var.X2();
                ooe ooeVar = this.k3;
                if (X2 && (W = ooeVar.z0.W(view)) != null) {
                    if (ooeVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -nm.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = pd2Var.getTranslationX();
                int layoutHeight = pd2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = ooeVar.z0.getMeasuredHeight() - ooeVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (pd2Var.Y2() && (r10 = ooeVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        ci9 W2 = ooeVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - nm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof pd2) || !((pd2) view2).Y2()) {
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

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k3.f1();
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ooe ooeVar = this.k3;
        if (action == 1) {
            if (!ooeVar.w0 && (ooeVar.G1 instanceof mxf) && ooeVar.Q0[0].getVisibility() == 0) {
                ooeVar.t1(0, false, true);
            }
            ooeVar.w0 = false;
        }
        if (ooeVar.f2) {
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
            ooeVar.X1.a(motionEvent);
        }
        return this.i3 || super.onTouchEvent(motionEvent);
    }

    @Override // ch9
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof pd2) && !((pd2) view).Q2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override // ch9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ooe ooeVar = this.k3;
        int i = 0;
        if (ooeVar.O0 != null) {
            int i2 = 0;
            while (true) {
                pwf[] pwfVarArr = ooeVar.O0;
                if (i2 >= pwfVarArr.length) {
                    break;
                }
                pwfVarArr[i2].invalidate();
                i2++;
            }
        }
        if (ooeVar.P0 != null) {
            while (true) {
                pwf[] pwfVarArr2 = ooeVar.P0;
                if (i >= pwfVarArr2.length) {
                    break;
                }
                pwfVarArr2[i].invalidate();
                i++;
            }
        }
        tne tneVar = ooeVar.I0;
        if (tneVar != null) {
            tneVar.invalidate();
        }
        tne tneVar2 = ooeVar.J0;
        if (tneVar2 != null) {
            tneVar2.invalidate();
        }
    }
}
