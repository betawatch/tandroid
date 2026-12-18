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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mca extends bn9 {
    public final /* synthetic */ byte j3;
    public final /* synthetic */ Object k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mca(byte b, Context context, Object obj) {
        super(context, null);
        this.j3 = b;
        this.k3 = obj;
    }

    @Override // bn9
    public final boolean N0(View view, float f, float f2) {
        switch (this.j3) {
            case 5:
                return true;
            case 8:
                if (!((o3d) this.k3).n) {
                    return true;
                }
                int M = cm.M(6.0f);
                RectF rectF = ((m3d) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.N0(view, f, f2);
        }
    }

    @Override // bn9
    public final boolean Y0() {
        switch (this.j3) {
            case 7:
                return getAdapter() != null && ((fvc) this.k3).A1 && getAdapter().b() <= 2;
            default:
                return super.Y0();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.j3) {
            case 8:
                super.addView(view, i, layoutParams);
                if (!((o3d) this.k3).c0) {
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

    @Override // bn9
    public final Integer c1(int i) {
        int i2;
        switch (this.j3) {
            case 1:
                return 0;
            case 2:
            default:
                return super.c1(i);
            case 3:
                i2 = ((SessionsActivity) this.k3).terminateAllSessionsRow;
                f6c f6cVar = this.r2;
                return i == i2 ? Integer.valueOf(j6c.p1(0.1f, j6c.u0(j6c.j7, f6cVar))) : Integer.valueOf(j6c.u0(j6c.c6, f6cVar));
        }
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.j3) {
            case 2:
                io3 io3Var = (io3) this.k3;
                ug6 ug6Var = io3Var.i0;
                pg3 pg3Var = io3Var.g0;
                wda wdaVar = io3Var.h0;
                if (wdaVar != null && pg3Var != null && ug6Var != null && wdaVar.q0) {
                    canvas.save();
                    invalidate();
                    int b = wdaVar.b() - 1;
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
                if (wdaVar != null && pg3Var != null && ug6Var != null && wdaVar.q0) {
                    canvas.restore();
                }
                if (wdaVar != null && wdaVar.s0 != null) {
                    canvas.save();
                    canvas.translate(wdaVar.s0.getLeft(), wdaVar.s0.getTranslationY() + wdaVar.s0.getTop());
                    wdaVar.s0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.j3) {
            case 1:
                LinearLayout linearLayout = ((fda) this.k3).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.j3) {
            case 6:
                lmb lmbVar = (lmb) this.k3;
                fq fqVar = lmbVar.e2;
                if (!(view instanceof pkb) || !lmbVar.K1) {
                    break;
                } else {
                    int b = lmbVar.l1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) fqVar.d;
                    canvas.rotate(arrayList.isEmpty() ? 0.0f : ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue(), (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) fqVar.e;
                    float floatValue = arrayList2.isEmpty() ? 0.0f : ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    ArrayList arrayList3 = (ArrayList) fqVar.f;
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

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.j3;
        f6c f6cVar = this.r2;
        Object obj = this.k3;
        switch (b) {
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || n03.e().h(motionEvent, ((j1b) obj).k1, null, f6cVar);
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                lmb lmbVar = (lmb) obj;
                if (lmbVar.K1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || n03.e().h(motionEvent, lmbVar.l1, lmbVar.f2, f6cVar);
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((rca) obj).a();
                break;
            case 5:
                ((t8b) obj).x0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 4:
                if (!((j1b) obj).p1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 5:
            default:
                super.requestLayout();
                break;
            case 6:
                if (!((lmb) obj).Z1) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.j3) {
            case 8:
                super.setAlpha(f);
                ((o3d) this.k3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // bn9, android.view.View
    public final void setTranslationY(float f) {
        switch (this.j3) {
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
    public /* synthetic */ mca(KeyEvent.Callback callback, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.j3 = b;
        this.k3 = callback;
    }
}
