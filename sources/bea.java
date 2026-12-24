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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bea extends uo9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bea(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }

    @Override // uo9
    public final boolean O0(View view, float f, float f2) {
        switch (this.i3) {
            case 5:
                return true;
            case 8:
                if (!((y5d) this.j3).n) {
                    return true;
                }
                int M = cn.M(6.0f);
                RectF rectF = ((w5d) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.O0(view, f, f2);
        }
    }

    @Override // uo9
    public final boolean Z0() {
        switch (this.i3) {
            case 7:
                return getAdapter() != null && ((rxc) this.j3).A1 && getAdapter().b() <= 2;
            default:
                return super.Z0();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.i3) {
            case 8:
                super.addView(view, i, layoutParams);
                if (!((y5d) this.j3).c0) {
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

    @Override // uo9
    public final Integer d1(int i) {
        int i2;
        switch (this.i3) {
            case 1:
                return 0;
            case 2:
            default:
                return super.d1(i);
            case 3:
                i2 = ((SessionsActivity) this.j3).terminateAllSessionsRow;
                h8c h8cVar = this.r2;
                return i == i2 ? Integer.valueOf(l8c.q1(0.1f, l8c.u0(l8c.j7, h8cVar))) : Integer.valueOf(l8c.u0(l8c.c6, h8cVar));
        }
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 2:
                np3 np3Var = (np3) this.j3;
                di6 di6Var = np3Var.i0;
                th3 th3Var = np3Var.g0;
                lfa lfaVar = np3Var.h0;
                if (lfaVar != null && th3Var != null && di6Var != null && lfaVar.q0) {
                    canvas.save();
                    invalidate();
                    int b = lfaVar.b() - 1;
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
                if (lfaVar != null && th3Var != null && di6Var != null && lfaVar.q0) {
                    canvas.restore();
                }
                if (lfaVar != null && lfaVar.s0 != null) {
                    canvas.save();
                    canvas.translate(lfaVar.s0.getLeft(), lfaVar.s0.getTranslationY() + lfaVar.s0.getTop());
                    lfaVar.s0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                LinearLayout linearLayout = ((uea) this.j3).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 6:
                iob iobVar = (iob) this.j3;
                fr frVar = iobVar.e2;
                if (!(view instanceof mmb) || !iobVar.K1) {
                    break;
                } else {
                    int b = iobVar.l1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) frVar.d;
                    canvas.rotate(arrayList.isEmpty() ? 0.0f : ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue(), (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) frVar.e;
                    float floatValue = arrayList2.isEmpty() ? 0.0f : ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    ArrayList arrayList3 = (ArrayList) frVar.f;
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

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        h8c h8cVar = this.r2;
        Object obj = this.j3;
        switch (b) {
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || p13.e().h(motionEvent, ((x2b) obj).k1, null, h8cVar);
            case 5:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 6:
                iob iobVar = (iob) obj;
                if (iobVar.K1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || p13.e().h(motionEvent, iobVar.l1, iobVar.f2, h8cVar);
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                ((gea) obj).a();
                break;
            case 5:
                ((pab) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 4:
                if (!((x2b) obj).p1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 5:
            default:
                super.requestLayout();
                break;
            case 6:
                if (!((iob) obj).Z1) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.i3) {
            case 8:
                super.setAlpha(f);
                ((y5d) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // uo9, android.view.View
    public final void setTranslationY(float f) {
        switch (this.i3) {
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
    public /* synthetic */ bea(KeyEvent.Callback callback, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.i3 = b;
        this.j3 = callback;
    }
}
