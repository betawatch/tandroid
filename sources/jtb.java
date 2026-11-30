// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jtb extends ra9 {
    public boolean f3;
    public float g3;
    public final /* synthetic */ nub h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jtb(nub nubVar, Context context) {
        super(context, null);
        this.h3 = nubVar;
    }

    @Override // ra9
    public final boolean I0(View view) {
        jtb jtbVar = this.h3.w0;
        View G = jtbVar.G(view);
        ub9 U = G == null ? null : jtbVar.U(G);
        return U == null || U.f != 2;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ub9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            fc2Var.getMessageObject();
            ImageReceiver avatarImage = fc2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = fc2Var.K2();
                nub nubVar = this.h3;
                if (K2 && (U = nubVar.w0.U(view)) != null) {
                    if (nubVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -hl.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = fc2Var.getTranslationX();
                int layoutHeight = fc2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = nubVar.w0.getMeasuredHeight() - nubVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (fc2Var.L2() && (r11 = nubVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        ub9 U2 = nubVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - hl.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if (!(view2 instanceof fc2) || !((fc2) view2).L2()) {
                            top = top2;
                            break;
                        }
                        top = top2;
                    }
                }
                if (layoutHeight - hl.M(48.0f) < top) {
                    layoutHeight = hl.M(48.0f) + top;
                }
                if (translationX != 0.0f) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - hl.M(44.0f);
                avatarImage.h(canvas, null);
                if (translationX != 0.0f) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override // ra9
    public final void n1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof fc2) && !((fc2) view).E2(f)) {
            return;
        }
        super.n1(view, f, f2, z);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h3.W0();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        nub nubVar = this.h3;
        if (action == 1) {
            if (!nubVar.t0 && (nubVar.D1 instanceof l0d) && nubVar.N0[0].getVisibility() == 0) {
                nubVar.j1(0, false, true);
            }
            nubVar.t0 = false;
        }
        if (nubVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.g3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.f3 && Math.abs(this.g3 - motionEvent.getX()) > hl.e) {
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
            nubVar.U1.a(motionEvent);
        }
        return this.f3 || super.onTouchEvent(motionEvent);
    }

    @Override // ra9, android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        nub nubVar = this.h3;
        int i = 0;
        if (nubVar.L0 != null) {
            int i2 = 0;
            while (true) {
                szc[] szcVarArr = nubVar.L0;
                if (i2 >= szcVarArr.length) {
                    break;
                }
                szcVarArr[i2].invalidate();
                i2++;
            }
        }
        if (nubVar.M0 != null) {
            while (true) {
                szc[] szcVarArr2 = nubVar.M0;
                if (i >= szcVarArr2.length) {
                    break;
                }
                szcVarArr2[i].invalidate();
                i++;
            }
        }
        mtb mtbVar = nubVar.F0;
        if (mtbVar != null) {
            mtbVar.invalidate();
        }
        mtb mtbVar2 = nubVar.G0;
        if (mtbVar2 != null) {
            mtbVar2.invalidate();
        }
    }
}
