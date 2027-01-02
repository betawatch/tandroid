// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b78 extends a89 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ Object j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b78(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }

    @Override // a89
    public final boolean O0(View view, float f, float f2) {
        switch (this.i3) {
            case 8:
                return true;
            case 12:
                if (!((rrf) this.j3).n) {
                    return true;
                }
                int M = pm.M(6.0f);
                RectF rectF = ((prf) view).c;
                float f3 = M;
                return rectF.left - f3 >= f || rectF.right + f3 <= f;
            default:
                return super.O0(view, f, f2);
        }
    }

    @Override // a89
    public final boolean Z0() {
        switch (this.i3) {
            case 11:
                return getAdapter() != null && ((ejf) this.j3).A1 && getAdapter().b() <= 2;
            default:
                return super.Z0();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.i3) {
            case 12:
                super.addView(view, i, layoutParams);
                if (!((rrf) this.j3).c0) {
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

    @Override // a89
    public final Integer d1(int i) {
        int i2;
        switch (this.i3) {
            case 4:
                return 0;
            case 5:
            default:
                return super.d1(i);
            case 6:
                i2 = ((SessionsActivity) this.j3).terminateAllSessionsRow;
                ave aveVar = this.r2;
                return i == i2 ? Integer.valueOf(eve.q1(0.1f, eve.u0(eve.j7, aveVar))) : Integer.valueOf(eve.u0(eve.c6, aveVar));
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        byte b = this.i3;
        int i = 0;
        Object obj = this.j3;
        switch (b) {
            case 0:
                c78 c78Var = (c78) obj;
                Paint paint = c78Var.x;
                RectF rectF = c78Var.s;
                RectF rectF2 = c78Var.r;
                RectF rectF3 = c78Var.n;
                h66 h66Var = c78Var.b;
                if (!c78Var.f.isEmpty()) {
                    float f = c78Var.e.f(false, c78Var.d);
                    double d = f;
                    int j = Utilities.j((int) Math.floor(d), r7.size() - 1, 0);
                    int j2 = Utilities.j((int) Math.ceil(d), r7.size() - 1, 0);
                    View m = h66Var.m(j);
                    View m2 = h66Var.m(j2);
                    if (m != null) {
                        view = m;
                    } else if (m2 != null) {
                        view = m2;
                    }
                    rectF3.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    if (m2 != null) {
                        m = m2;
                    }
                    rectF2.set(m.getLeft(), m.getTop(), m.getRight(), m.getBottom());
                    pm.Z1(f - j, rectF3, rectF2, rectF);
                    paint.setColor(c78Var.y);
                    float height = rectF.height() / 2.0f;
                    canvas.drawRoundRect(rectF, height, height, paint);
                    super.dispatchDraw(canvas);
                    break;
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                mj3 mj3Var = (mj3) obj;
                h66 h66Var2 = mj3Var.i0;
                wb3 wb3Var = mj3Var.g0;
                uw9 uw9Var = mj3Var.h0;
                if (uw9Var != null && wb3Var != null && h66Var2 != null && uw9Var.q0) {
                    canvas.save();
                    invalidate();
                    int b2 = uw9Var.b() - 1;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.U(childAt) == b2) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (uw9Var != null && wb3Var != null && h66Var2 != null && uw9Var.q0) {
                    canvas.restore();
                }
                if (uw9Var != null && uw9Var.s0 != null) {
                    canvas.save();
                    canvas.translate(uw9Var.s0.getLeft(), uw9Var.s0.getTranslationY() + uw9Var.s0.getTop());
                    uw9Var.s0.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                o59 o59Var = (o59) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && o59Var.getPullingLeftProgress() > 0.95f) {
                        o59Var.o();
                    } else if (o59Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator = o59Var.C0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(o59Var.F0, 0.0f);
                        o59Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new ds8(o59Var, (byte) 11));
                        o59Var.C0.setDuration(150L);
                        o59Var.C0.start();
                    }
                }
                break;
            case 4:
                LinearLayout linearLayout = ((dw9) obj).f;
                if (linearLayout == null || linearLayout.getAlpha() <= 0.5f) {
                    break;
                }
                break;
            case 10:
                qaf qafVar = (qaf) obj;
                if (motionEvent.getAction() == 0 && motionEvent.getY() < qafVar.D0(true) - getTop()) {
                    qafVar.dismiss();
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                a69 a69Var = ((o59) obj).p0;
                if (a69Var == null || !(view instanceof m59) || !((m59) view).e.equals(a69Var)) {
                    break;
                }
                break;
            case 9:
                i2b i2bVar = (i2b) obj;
                sq sqVar = i2bVar.e2;
                if (!(view instanceof p0b) || !i2bVar.K1) {
                    break;
                } else {
                    int b2 = i2bVar.l1.W(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) sqVar.d;
                    canvas.rotate(arrayList.isEmpty() ? 0.0f : ((Float) arrayList.get(b2 - ((b2 / 6) * 6))).floatValue(), (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) sqVar.e;
                    float floatValue = arrayList2.isEmpty() ? 0.0f : ((Float) arrayList2.get(b2 - ((b2 / 6) * 6))).floatValue();
                    ArrayList arrayList3 = (ArrayList) sqVar.f;
                    canvas.translate(floatValue, arrayList3.isEmpty() ? 0.0f : ((Float) arrayList3.get(b2 - ((b2 / 6) * 6))).floatValue());
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    invalidate();
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.i3) {
            case 0:
                super.invalidate();
                p68 p68Var = ((c78) this.j3).J;
                if (p68Var != null) {
                    p68Var.run();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        ave aveVar = this.r2;
        Object obj = this.j3;
        switch (b) {
            case 7:
                return super.onInterceptTouchEvent(motionEvent) || aw2.e().h(motionEvent, ((wha) obj).k1, null, aveVar);
            case 8:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 9:
                i2b i2bVar = (i2b) obj;
                if (i2bVar.K1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                return super.onInterceptTouchEvent(motionEvent) || aw2.e().h(motionEvent, i2bVar.l1, i2bVar.f2, aveVar);
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((rv9) obj).a();
                break;
            case 8:
                ((mpa) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 1:
                w49 w49Var = (w49) this.j3;
                n47 n47Var = w49Var.N;
                if (n47Var != null) {
                    n47Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
                }
                super.onMeasure(i, i2);
                w49Var.f();
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        switch (this.i3) {
            case 10:
                return true;
            default:
                return super.onRequestFocusInDescendants(i, rect);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        switch (this.i3) {
            case 10:
                break;
            default:
                super.requestChildFocus(view, view2);
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (!((wha) obj).p1) {
                    super.requestLayout();
                    break;
                }
                break;
            case 8:
            default:
                super.requestLayout();
                break;
            case 9:
                if (!((i2b) obj).Z1) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.i3) {
            case 12:
                super.setAlpha(f);
                ((rrf) this.j3).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // a89, android.view.View
    public final void setTranslationY(float f) {
        switch (this.i3) {
            case 11:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b78(KeyEvent.Callback callback, Context context, ave aveVar, byte b) {
        super(context, aveVar);
        this.i3 = b;
        this.j3 = callback;
    }

    private final void I1(View view, View view2) {
    }
}
