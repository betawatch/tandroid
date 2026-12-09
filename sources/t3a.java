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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t3a extends hf9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ Object h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t3a(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }

    @Override // hf9
    public final boolean M0(View view, float f, float f2) {
        switch (this.g3) {
            case 5:
                return true;
            case 8:
                if (!((lrc) this.h3).n) {
                    return true;
                }
                int M = bm.M(6.0f);
                RectF rectF = ((jrc) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.M0(view, f, f2);
        }
    }

    @Override // hf9
    public final boolean X0() {
        switch (this.g3) {
            case 7:
                return getAdapter() != null && ((nkc) this.h3).x1 && getAdapter().b() <= 2;
            default:
                return super.X0();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.g3) {
            case 8:
                super.addView(view, i, layoutParams);
                if (!((lrc) this.h3).W) {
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

    @Override // hf9
    public final Integer b1(int i) {
        int i2;
        switch (this.g3) {
            case 1:
                return 0;
            case 2:
            default:
                return super.b1(i);
            case 3:
                i2 = ((SessionsActivity) this.h3).terminateAllSessionsRow;
                iwb iwbVar = this.o2;
                return i == i2 ? Integer.valueOf(nwb.r1(0.1f, nwb.w0(nwb.p7, iwbVar))) : Integer.valueOf(nwb.w0(nwb.i6, iwbVar));
        }
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 2:
                il3 il3Var = (il3) this.h3;
                ra6 ra6Var = il3Var.f0;
                je3 je3Var = il3Var.d0;
                d5a d5aVar = il3Var.e0;
                if (d5aVar != null && je3Var != null && ra6Var != null && d5aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = d5aVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.S(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (d5aVar != null && je3Var != null && ra6Var != null && d5aVar.n0) {
                    canvas.restore();
                }
                if (d5aVar != null && d5aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(d5aVar.p0.getLeft(), d5aVar.p0.getTranslationY() + d5aVar.p0.getTop());
                    d5aVar.p0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                LinearLayout linearLayout = ((m4a) this.h3).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.g3) {
            case 6:
                fdb fdbVar = (fdb) this.h3;
                dq dqVar = fdbVar.b2;
                if (!(view instanceof ibb) || !fdbVar.H1) {
                    break;
                } else {
                    int b = fdbVar.i1.U(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) dqVar.d;
                    canvas.rotate(arrayList.isEmpty() ? 0.0f : ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue(), (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) dqVar.e;
                    float floatValue = arrayList2.isEmpty() ? 0.0f : ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    ArrayList arrayList3 = (ArrayList) dqVar.f;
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

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        iwb iwbVar = this.o2;
        Object obj = this.h3;
        switch (b) {
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || yy2.e().h(motionEvent, ((jsa) obj).h1, null, iwbVar);
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                fdb fdbVar = (fdb) obj;
                if (fdbVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || yy2.e().h(motionEvent, fdbVar.i1, fdbVar.c2, iwbVar);
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((y3a) obj).a();
                break;
            case 5:
                ((qza) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 4:
                if (!((jsa) obj).m1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 5:
            default:
                super.requestLayout();
                break;
            case 6:
                if (!((fdb) obj).W1) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.g3) {
            case 8:
                super.setAlpha(f);
                ((lrc) this.h3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // hf9, android.view.View
    public final void setTranslationY(float f) {
        switch (this.g3) {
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
    public /* synthetic */ t3a(KeyEvent.Callback callback, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.g3 = b;
        this.h3 = callback;
    }
}
