// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h7 extends LinearLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(wb6 wb6Var, Context context) {
        super(context);
        this.c = wb6Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        setWillNotDraw(false);
    }

    public static boolean a(View view, View view2) {
        if (view == view2) {
            return true;
        }
        if (view.getParent() != null) {
            return view.getParent() instanceof View ? a((View) view.getParent(), view2) : view.getParent() == view2 || view.getRootView() == view2;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                super.dispatchDraw(canvas);
                ((t3c) this.b).e(canvas, ((t58) obj).getX() - cn.M(50.0f), getHeight() / 2.0f);
                break;
            case 2:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                d5d d5dVar = (d5d) obj;
                d5dVar.d(getX(), getY());
                canvas.drawRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), d5dVar.b());
                super.dispatchDraw(canvas);
                break;
            case 6:
                canvas.save();
                xkc xkcVar = (xkc) obj;
                float e = ((io) this.b).e(xkcVar.y);
                if (e > 0.0f) {
                    if (xkcVar.c == null) {
                        xkcVar.c = new rua(this);
                    }
                    canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
                    xkcVar.c.a(canvas, e);
                    canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
                }
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 3:
                int[] iArr = (int[]) this.c;
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (!dispatchTouchEvent) {
                    getLocationOnScreen(iArr);
                    motionEvent.offsetLocation(iArr[0], iArr[1]);
                    if (motionEvent.getAction() == 0) {
                        List j = cn.j();
                        if (j != null && j.size() > 1) {
                            for (int size = j.size() - 2; size >= 0; size--) {
                                View view = (View) j.get(size);
                                if (!a(this, view)) {
                                    view.getLocationOnScreen(iArr);
                                    motionEvent.offsetLocation(-iArr[0], -iArr[1]);
                                    dispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
                                    if (dispatchTouchEvent) {
                                        this.b = view;
                                        return true;
                                    }
                                    motionEvent.offsetLocation(iArr[0], iArr[1]);
                                }
                            }
                        }
                    } else {
                        View view2 = (View) this.b;
                        if (view2 != null) {
                            view2.getLocationOnScreen(iArr);
                            motionEvent.offsetLocation(-iArr[0], -iArr[1]);
                            dispatchTouchEvent = view2.dispatchTouchEvent(motionEvent);
                        }
                    }
                }
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    this.b = null;
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 7:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((gc) this.b);
                getViewTreeObserver().addOnWindowFocusChangeListener(((kgd) this.c).O);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 7:
                getViewTreeObserver().removeOnPreDrawListener((gc) this.b);
                getViewTreeObserver().removeOnWindowFocusChangeListener(((kgd) this.c).O);
                super.onDetachedFromWindow();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Layout layout;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 4:
                Paint paint = (Paint) this.b;
                super.onDraw(canvas);
                wb6 wb6Var = (wb6) obj;
                TextView textView = (TextView) getChildAt(wb6Var.K0);
                int i = wb6Var.L0;
                TextView textView2 = i != -1 ? (TextView) getChildAt(i) : null;
                paint.setColor(textView.getCurrentTextColor());
                float y = ((textView.getY() + textView.getHeight()) - textView.getPaddingBottom()) + cn.M(3.0f);
                Layout layout2 = textView.getLayout();
                layout = textView2 != null ? textView2.getLayout() : null;
                float interpolation = layout == null ? 0.0f : k93.f.getInterpolation(wb6Var.M0);
                float V1 = cn.V1(layout2.getPrimaryHorizontal(layout2.getLineStart(0)) + textView.getX(), textView2 != null ? layout.getPrimaryHorizontal(layout2.getLineStart(0)) + textView2.getX() : 0.0f, interpolation);
                canvas.drawLine(V1, y, cn.V1(layout2.getPrimaryHorizontal(layout2.getLineEnd(0)) - layout2.getPrimaryHorizontal(layout2.getLineStart(0)), layout != null ? layout.getPrimaryHorizontal(layout.getLineEnd(0)) - layout.getPrimaryHorizontal(layout.getLineStart(0)) : 0.0f, interpolation) + V1, y, paint);
                break;
            case 5:
                Paint paint2 = (Paint) this.b;
                super.onDraw(canvas);
                xc8 xc8Var = (xc8) obj;
                TextView textView3 = (TextView) getChildAt(xc8Var.C0);
                int i2 = xc8Var.D0;
                TextView textView4 = i2 != -1 ? (TextView) getChildAt(i2) : null;
                paint2.setColor(textView3.getCurrentTextColor());
                float y2 = ((textView3.getY() + textView3.getHeight()) - textView3.getPaddingBottom()) + cn.M(3.0f);
                Layout layout3 = textView3.getLayout();
                if (layout3 != null) {
                    layout = textView4 != null ? textView4.getLayout() : null;
                    float interpolation2 = layout == null ? 0.0f : k93.f.getInterpolation(xc8Var.E0);
                    float V12 = cn.V1(layout3.getPrimaryHorizontal(layout3.getLineStart(0)) + textView3.getX(), layout != null ? layout.getPrimaryHorizontal(layout3.getLineStart(0)) + textView4.getX() : 0.0f, interpolation2);
                    canvas.drawLine(V12, y2, cn.V1(layout3.getPrimaryHorizontal(layout3.getLineEnd(0)) - layout3.getPrimaryHorizontal(layout3.getLineStart(0)), layout != null ? layout.getPrimaryHorizontal(layout.getLineEnd(0)) - layout.getPrimaryHorizontal(layout.getLineStart(0)) : 0.0f, interpolation2) + V12, y2, paint2);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f = 0.0f;
        float f2 = 14.0f;
        int i3 = 0;
        switch (this.a) {
            case 0:
                t7 t7Var = (t7) this.c;
                t7Var.b.measure(i, i2);
                iz8 swipeBack = t7Var.b.getSwipeBack();
                View view = (View) this.b;
                if (swipeBack != null) {
                    view.getLayoutParams().width = t7Var.b.getSwipeBack().getChildAt(0).getMeasuredWidth();
                } else {
                    view.getLayoutParams().width = t7Var.b.getMeasuredWidth() - cn.M(16.0f);
                }
                super.onMeasure(i, i2);
                break;
            case 4:
                int size = (View.MeasureSpec.getSize(i) / getChildCount()) - cn.M(8.0f);
                for (int i4 = 0; i4 < getChildCount(); i4++) {
                    TextView textView = (TextView) getChildAt(i4);
                    f = Math.max(f, (k09.e(textView, textView.getPaint()) / textView.getPaint().getTextSize()) * cn.M(14.0f));
                }
                float f3 = size;
                if (f > f3 && size > 0) {
                    f2 = (f3 * 14.0f) / f;
                }
                while (i3 < getChildCount()) {
                    ((TextView) getChildAt(i3)).setTextSize(1, f2);
                    i3++;
                }
                super.onMeasure(i, i2);
                break;
            case 5:
                int size2 = (View.MeasureSpec.getSize(i) / getChildCount()) - cn.M(8.0f);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    TextView textView2 = (TextView) getChildAt(i5);
                    f = Math.max(f, (k09.e(textView2, textView2.getPaint()) / textView2.getPaint().getTextSize()) * cn.M(14.0f));
                }
                float f4 = size2;
                if (f > f4 && size2 > 0) {
                    f2 = (f4 * 14.0f) / f;
                }
                while (i3 < getChildCount()) {
                    ((TextView) getChildAt(i3)).setTextSize(1, f2);
                    i3++;
                }
                super.onMeasure(i, i2);
                break;
            case 7:
                super.onMeasure(i, 0);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(t7 t7Var, Context context, View view) {
        super(context);
        this.c = t7Var;
        this.b = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(kgd kgdVar, Context context) {
        super(context);
        this.c = kgdVar;
        this.b = new gc(this, (byte) 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(xkc xkcVar, Context context) {
        super(context);
        this.c = xkcVar;
        this.b = new io(360L, this, k93.h);
    }

    public h7(Activity activity, d5d d5dVar) {
        super(activity);
        this.b = new RectF();
        this.c = d5dVar;
        d5dVar.a(this);
    }

    public h7(Context context) {
        super(context);
        this.c = new int[2];
        this.b = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(xc8 xc8Var, Context context) {
        super(context);
        this.c = xc8Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(Context context, t3c t3cVar, t58 t58Var) {
        super(context);
        this.b = t3cVar;
        this.c = t58Var;
    }
}
