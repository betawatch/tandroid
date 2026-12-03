// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ivb extends mc9 {
    public boolean f3;
    public float g3;
    public final /* synthetic */ mwb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ivb(mwb mwbVar, Context context) {
        super(context, null);
        this.h3 = mwbVar;
    }

    @Override // mc9
    public final boolean J0(View view) {
        ivb ivbVar = this.h3.w0;
        View G = ivbVar.G(view);
        pd9 U = G == null ? null : ivbVar.U(G);
        return U == null || U.f != 2;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pd9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof md2) {
            md2 md2Var = (md2) view;
            md2Var.getMessageObject();
            ImageReceiver avatarImage = md2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = md2Var.K2();
                mwb mwbVar = this.h3;
                if (K2 && (U = mwbVar.w0.U(view)) != null) {
                    if (mwbVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -pl.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = md2Var.getTranslationX();
                int layoutHeight = md2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = mwbVar.w0.getMeasuredHeight() - mwbVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (md2Var.L2() && (r11 = mwbVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        pd9 U2 = mwbVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - pl.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof md2) || !((md2) view2).L2()) {
                            top = top2;
                            break;
                        }
                        top = top2;
                    }
                }
                if (layoutHeight - pl.M(48.0f) < top) {
                    layoutHeight = pl.M(48.0f) + top;
                }
                if (translationX != 0.0f) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - pl.M(44.0f);
                avatarImage.h(canvas, null);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h3.X0();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        mwb mwbVar = this.h3;
        if (action == 1) {
            if (!mwbVar.t0 && (mwbVar.D1 instanceof o2d) && mwbVar.N0[0].getVisibility() == 0) {
                mwbVar.k1(0, false, true);
            }
            mwbVar.t0 = false;
        }
        if (mwbVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.g3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.f3 && Math.abs(this.g3 - motionEvent.getX()) > pl.e) {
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
            mwbVar.U1.a(motionEvent);
        }
        return this.f3 || super.onTouchEvent(motionEvent);
    }

    @Override // mc9
    public final void r1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof md2) && !((md2) view).E2(f)) {
            return;
        }
        super.r1(view, f, f2, z);
    }

    @Override // mc9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        mwb mwbVar = this.h3;
        int i = 0;
        if (mwbVar.L0 != null) {
            int i2 = 0;
            while (true) {
                r1d[] r1dVarArr = mwbVar.L0;
                if (i2 >= r1dVarArr.length) {
                    break;
                }
                r1dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (mwbVar.M0 != null) {
            while (true) {
                r1d[] r1dVarArr2 = mwbVar.M0;
                if (i >= r1dVarArr2.length) {
                    break;
                }
                r1dVarArr2[i].invalidate();
                i++;
            }
        }
        lvb lvbVar = mwbVar.F0;
        if (lvbVar != null) {
            lvbVar.invalidate();
        }
        lvb lvbVar2 = mwbVar.G0;
        if (lvbVar2 != null) {
            lvbVar2.invalidate();
        }
    }
}
