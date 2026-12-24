// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cac extends uo9 {
    public boolean i3;
    public float j3;
    public final /* synthetic */ hbc k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cac(hbc hbcVar, Context context) {
        super(context, null);
        this.k3 = hbcVar;
    }

    @Override // uo9
    public final boolean M0(View view) {
        cac cacVar = this.k3.z0;
        View I = cacVar.I(view);
        vp9 W = I == null ? null : cacVar.W(I);
        if (W == null) {
            return true;
        }
        int i = W.f;
        fe2 fe2Var = fe2.a;
        return i != 10;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vp9 W;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            eg2Var.getMessageObject();
            ImageReceiver avatarImage = eg2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean U2 = eg2Var.U2();
                hbc hbcVar = this.k3;
                if (U2 && (W = hbcVar.z0.W(view)) != null) {
                    if (hbcVar.z0.N(W.b() - 1) != null) {
                        avatarImage.P0 = -cn.M(1000.0f);
                        avatarImage.g(canvas);
                        return drawChild;
                    }
                }
                float translationX = eg2Var.getTranslationX();
                int layoutHeight = eg2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = hbcVar.z0.getMeasuredHeight() - hbcVar.z0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (eg2Var.V2() && (r10 = hbcVar.z0.W(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        vp9 W2 = hbcVar.z0.N(W2.b() + 1);
                        if (W2 == null) {
                            break;
                        }
                        View view2 = W2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - cn.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof eg2) || !((eg2) view2).V2()) {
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

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k3.f1();
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        hbc hbcVar = this.k3;
        if (action == 1) {
            if (!hbcVar.w0 && (hbcVar.G1 instanceof zjd) && hbcVar.Q0[0].getVisibility() == 0) {
                hbcVar.s1(0, false, true);
            }
            hbcVar.w0 = false;
        }
        if (hbcVar.f2) {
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
            hbcVar.X1.a(motionEvent);
        }
        return this.i3 || super.onTouchEvent(motionEvent);
    }

    @Override // uo9
    public final void s1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof eg2) && !((eg2) view).N2(f)) {
            return;
        }
        super.s1(view, f, f2, z);
    }

    @Override // uo9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        hbc hbcVar = this.k3;
        int i = 0;
        if (hbcVar.O0 != null) {
            int i2 = 0;
            while (true) {
                djd[] djdVarArr = hbcVar.O0;
                if (i2 >= djdVarArr.length) {
                    break;
                }
                djdVarArr[i2].invalidate();
                i2++;
            }
        }
        if (hbcVar.P0 != null) {
            while (true) {
                djd[] djdVarArr2 = hbcVar.P0;
                if (i >= djdVarArr2.length) {
                    break;
                }
                djdVarArr2[i].invalidate();
                i++;
            }
        }
        gac gacVar = hbcVar.I0;
        if (gacVar != null) {
            gacVar.invalidate();
        }
        gac gacVar2 = hbcVar.J0;
        if (gacVar2 != null) {
            gacVar2.invalidate();
        }
    }
}
