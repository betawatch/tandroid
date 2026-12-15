// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uzb extends eg9 {
    public boolean g3;
    public float h3;
    public final /* synthetic */ y0c i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uzb(y0c y0cVar, Context context) {
        super(context, null);
        this.i3 = y0cVar;
    }

    @Override // eg9
    public final boolean L0(View view) {
        uzb uzbVar = this.i3.w0;
        View H = uzbVar.H(view);
        fh9 V = H == null ? null : uzbVar.V(H);
        if (V == null) {
            return true;
        }
        int i = V.f;
        bc2 bc2Var = bc2.a;
        return i != 10;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fh9 V;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            yd2Var.getMessageObject();
            ImageReceiver avatarImage = yd2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean L2 = yd2Var.L2();
                y0c y0cVar = this.i3;
                if (L2 && (V = y0cVar.w0.V(view)) != null) {
                    if (y0cVar.w0.M(V.b() - 1) != null) {
                        avatarImage.M0 = -bm.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = yd2Var.getTranslationX();
                int layoutHeight = yd2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = y0cVar.w0.getMeasuredHeight() - y0cVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (yd2Var.M2() && (r11 = y0cVar.w0.V(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        fh9 V2 = y0cVar.w0.M(V2.b() + 1);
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

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i3.Y0();
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        y0c y0cVar = this.i3;
        if (action == 1) {
            if (!y0cVar.t0 && (y0cVar.D1 instanceof b7d) && y0cVar.N0[0].getVisibility() == 0) {
                y0cVar.l1(0, false, true);
            }
            y0cVar.t0 = false;
        }
        if (y0cVar.c2) {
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
            y0cVar.U1.a(motionEvent);
        }
        return this.g3 || super.onTouchEvent(motionEvent);
    }

    @Override // eg9
    public final void r1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof yd2) && !((yd2) view).E2(f)) {
            return;
        }
        super.r1(view, f, f2, z);
    }

    @Override // eg9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        y0c y0cVar = this.i3;
        int i = 0;
        if (y0cVar.L0 != null) {
            int i2 = 0;
            while (true) {
                e6d[] e6dVarArr = y0cVar.L0;
                if (i2 >= e6dVarArr.length) {
                    break;
                }
                e6dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (y0cVar.M0 != null) {
            while (true) {
                e6d[] e6dVarArr2 = y0cVar.M0;
                if (i >= e6dVarArr2.length) {
                    break;
                }
                e6dVarArr2[i].invalidate();
                i++;
            }
        }
        yzb yzbVar = y0cVar.F0;
        if (yzbVar != null) {
            yzbVar.invalidate();
        }
        yzb yzbVar2 = y0cVar.G0;
        if (yzbVar2 != null) {
            yzbVar2.invalidate();
        }
    }
}
