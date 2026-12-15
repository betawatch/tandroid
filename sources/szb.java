// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class szb extends dg9 {
    public boolean g3;
    public float h3;
    public final /* synthetic */ w0c i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public szb(w0c w0cVar, Context context) {
        super(context, null);
        this.i3 = w0cVar;
    }

    @Override // dg9
    public final boolean L0(View view) {
        szb szbVar = this.i3.w0;
        View H = szbVar.H(view);
        eh9 V = H == null ? null : szbVar.V(H);
        if (V == null) {
            return true;
        }
        int i = V.f;
        bc2 bc2Var = bc2.a;
        return i != 10;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eh9 V;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getMessageObject();
            ImageReceiver avatarImage = yd2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean L2 = yd2Var.L2();
                w0c w0cVar = this.i3;
                if (L2 && (V = w0cVar.w0.V(view)) != null) {
                    if (w0cVar.w0.M(V.b() - 1) != null) {
                        avatarImage.M0 = -bm.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = yd2Var.getTranslationX();
                int layoutHeight = yd2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = w0cVar.w0.getMeasuredHeight() - w0cVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (yd2Var.M2() && (r11 = w0cVar.w0.V(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        eh9 V2 = w0cVar.w0.M(V2.b() + 1);
                        if (V2 == null) {
                            break;
                        }
                        View view2 = V2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - bm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof yd2) || !((yd2) view2).M2()) {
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
                avatarImage.h(canvas, null);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i3.Y0();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        w0c w0cVar = this.i3;
        if (action == 1) {
            if (!w0cVar.t0 && (w0cVar.D1 instanceof z6d) && w0cVar.N0[0].getVisibility() == 0) {
                w0cVar.l1(0, false, true);
            }
            w0cVar.t0 = false;
        }
        if (w0cVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.h3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.g3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.g3 && Math.abs(this.h3 - motionEvent.getX()) > bm.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.g3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.g3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            w0cVar.U1.a(motionEvent);
        }
        return this.g3 || super.onTouchEvent(motionEvent);
    }

    @Override // dg9
    public final void r1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof yd2) && !((yd2) view).E2(f)) {
            return;
        }
        super.r1(view, f, f2, z);
    }

    @Override // dg9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        w0c w0cVar = this.i3;
        int i = 0;
        if (w0cVar.L0 != null) {
            int i2 = 0;
            while (true) {
                c6d[] c6dVarArr = w0cVar.L0;
                if (i2 >= c6dVarArr.length) {
                    break;
                }
                c6dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (w0cVar.M0 != null) {
            while (true) {
                c6d[] c6dVarArr2 = w0cVar.M0;
                if (i >= c6dVarArr2.length) {
                    break;
                }
                c6dVarArr2[i].invalidate();
                i++;
            }
        }
        wzb wzbVar = w0cVar.F0;
        if (wzbVar != null) {
            wzbVar.invalidate();
        }
        wzb wzbVar2 = w0cVar.G0;
        if (wzbVar2 != null) {
            wzbVar2.invalidate();
        }
    }
}
