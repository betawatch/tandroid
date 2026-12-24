// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class r6a extends bi9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ Object g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r6a(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }

    @Override // bi9
    public final boolean O0(View view, float f, float f2) {
        switch (this.f3) {
            case 5:
                return true;
            case 8:
                if (!((nwc) this.g3).n) {
                    return true;
                }
                int M = bm.M(6.0f);
                RectF rectF = ((lwc) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.O0(view, f, f2);
        }
    }

    @Override // bi9
    public final boolean Z0() {
        switch (this.f3) {
            case 7:
                return getAdapter() != null && ((jpc) this.g3).x1 && getAdapter().b() <= 2;
            default:
                return super.Z0();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.f3) {
            case 8:
                super.addView(view, i, layoutParams);
                if (!((nwc) this.g3).W) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setAlpha(1.0f);
                    break;
                } else {
                    view.setScaleX(0.3f);
                    view.setScaleY(0.3f);
                    view.setAlpha(0.0f);
                    break;
                }
            default:
                super.addView(view, i, layoutParams);
                break;
        }
    }

    @Override // bi9
    public final Integer d1(int i) {
        int i2;
        switch (this.f3) {
            case 1:
                return 0;
            case 2:
            default:
                return super.d1(i);
            case 3:
                i2 = ((SessionsActivity) this.g3).terminateAllSessionsRow;
                k0c k0cVar = this.o2;
                return i == i2 ? Integer.valueOf(p0c.p1(0.1f, p0c.u0(p0c.j7, k0cVar))) : Integer.valueOf(p0c.u0(p0c.c6, k0cVar));
        }
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.f3) {
            case 2:
                ul3 ul3Var = (ul3) this.g3;
                cc6 cc6Var = ul3Var.f0;
                qe3 qe3Var = ul3Var.d0;
                b8a b8aVar = ul3Var.e0;
                if (b8aVar != null && qe3Var != null && cc6Var != null && b8aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = b8aVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.U(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (b8aVar != null && qe3Var != null && cc6Var != null && b8aVar.n0) {
                    canvas.restore();
                }
                if (b8aVar != null && b8aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(b8aVar.p0.getLeft(), b8aVar.p0.getTranslationY() + b8aVar.p0.getTop());
                    b8aVar.p0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                LinearLayout linearLayout = ((k7a) this.g3).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.f3) {
            case 6:
                ngb ngbVar = (ngb) this.g3;
                eq eqVar = ngbVar.b2;
                if (!(view instanceof reb) || !ngbVar.H1) {
                    break;
                } else {
                    int b = ngbVar.i1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) eqVar.d;
                    canvas.rotate(arrayList.isEmpty() ? 0.0f : ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue(), (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) eqVar.e;
                    float floatValue = arrayList2.isEmpty() ? 0.0f : ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    ArrayList arrayList3 = (ArrayList) eqVar.f;
                    canvas.translate(floatValue, arrayList3.isEmpty() ? 0.0f : ((Float) arrayList3.get(b - ((b / 6) * 6))).floatValue());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    invalidate();
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        k0c k0cVar = this.o2;
        Object obj = this.g3;
        switch (b) {
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || fz2.e().h(motionEvent, ((hva) obj).h1, null, k0cVar);
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                ngb ngbVar = (ngb) obj;
                if (ngbVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || fz2.e().h(motionEvent, ngbVar.i1, ngbVar.c2, k0cVar);
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((w6a) obj).a();
                break;
            case 5:
                ((u2b) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 4:
                if (!((hva) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 5:
            default:
                super.requestLayout();
                break;
            case 6:
                if (!((ngb) obj).W1) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.f3) {
            case 8:
                super.setAlpha(f);
                ((nwc) this.g3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // bi9, android.view.View
    public final void setTranslationY(float f) {
        switch (this.f3) {
            case 7:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r6a(KeyEvent.Callback callback, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        this.g3 = callback;
    }
}
