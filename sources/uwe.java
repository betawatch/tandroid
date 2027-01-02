// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uwe extends a89 {
    public boolean i3;
    public float j3;
    public final /* synthetic */ oxe k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwe(oxe oxeVar, Context context) {
        super(context, null);
        this.k3 = oxeVar;
    }

    @Override // a89
    public final boolean M0(View view) {
        uwe uweVar = this.k3.z0;
        View I = uweVar.I(view);
        z89 W = I == null ? null : uweVar.W(I);
        if (W == null) {
            return true;
        }
        int i = W.f;
        s92 s92Var = s92.a;
        return i != 10;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z89 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof nb2) {
            nb2 nb2Var = (nb2) view;
            nb2Var.getMessageObject();
            ImageReceiver avatarImage = nb2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean X2 = nb2Var.X2();
                oxe oxeVar = this.k3;
                if (X2 && (W = oxeVar.z0.W(view)) != null) {
                    if (oxeVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -pm.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = nb2Var.getTranslationX();
                int layoutHeight = nb2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = oxeVar.z0.getMeasuredHeight() - oxeVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (nb2Var.Y2() && (r10 = oxeVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        z89 W2 = oxeVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - pm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof nb2) || !((nb2) view2).Y2()) {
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

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k3.f1();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        oxe oxeVar = this.k3;
        if (action == 1) {
            if (!oxeVar.w0 && (oxeVar.G1 instanceof b5g) && oxeVar.Q0[0].getVisibility() == 0) {
                oxeVar.t1(0, false, true);
            }
            oxeVar.w0 = false;
        }
        if (oxeVar.f2) {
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
            oxeVar.X1.a(motionEvent);
        }
        return this.i3 || super.onTouchEvent(motionEvent);
    }

    @Override // a89
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof nb2) && !((nb2) view).Q2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override // a89, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        oxe oxeVar = this.k3;
        int i = 0;
        if (oxeVar.O0 != null) {
            int i2 = 0;
            while (true) {
                g4g[] g4gVarArr = oxeVar.O0;
                if (i2 >= g4gVarArr.length) {
                    break;
                }
                g4gVarArr[i2].invalidate();
                i2++;
            }
        }
        if (oxeVar.P0 != null) {
            while (true) {
                g4g[] g4gVarArr2 = oxeVar.P0;
                if (i >= g4gVarArr2.length) {
                    break;
                }
                g4gVarArr2[i].invalidate();
                i++;
            }
        }
        ywe yweVar = oxeVar.I0;
        if (yweVar != null) {
            yweVar.invalidate();
        }
        ywe yweVar2 = oxeVar.J0;
        if (yweVar2 != null) {
            yweVar2.invalidate();
        }
    }
}
