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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f7 extends LinearLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(u56 u56Var, Context context) {
        super(context);
        this.c = u56Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStrokeWidth(nm.M(2.0f));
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
                ((mie) this.b).e(canvas, ((c08) obj).getX() - nm.M(50.0f), getHeight() / 2.0f);
                break;
            case 2:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                gkf gkfVar = (gkf) obj;
                gkfVar.d(getX(), getY());
                canvas.drawRoundRect(rectF, nm.M(20.0f), nm.M(20.0f), gkfVar.b());
                super.dispatchDraw(canvas);
                break;
            case 6:
                canvas.save();
                qze qzeVar = (qze) obj;
                float e = ((sn) this.b).e(qzeVar.y);
                if (e > 0.0f) {
                    if (qzeVar.c == null) {
                        qzeVar.c = new uma(this);
                    }
                    canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
                    qzeVar.c.a(canvas, e);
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
                        List j = nm.j();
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
                getViewTreeObserver().addOnPreDrawListener((ec) this.b);
                getViewTreeObserver().addOnWindowFocusChangeListener(((gvf) this.c).O);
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
                getViewTreeObserver().removeOnPreDrawListener((ec) this.b);
                getViewTreeObserver().removeOnWindowFocusChangeListener(((gvf) this.c).O);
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
                u56 u56Var = (u56) obj;
                TextView textView = (TextView) getChildAt(u56Var.K0);
                int i = u56Var.L0;
                TextView textView2 = i != -1 ? (TextView) getChildAt(i) : null;
                paint.setColor(textView.getCurrentTextColor());
                float y = ((textView.getY() + textView.getHeight()) - textView.getPaddingBottom()) + nm.M(3.0f);
                Layout layout2 = textView.getLayout();
                layout = textView2 != null ? textView2.getLayout() : null;
                float interpolation = layout == null ? 0.0f : i63.f.getInterpolation(u56Var.M0);
                float V1 = nm.V1(layout2.getPrimaryHorizontal(layout2.getLineStart(0)) + textView.getX(), textView2 != null ? layout.getPrimaryHorizontal(layout2.getLineStart(0)) + textView2.getX() : 0.0f, interpolation);
                canvas.drawLine(V1, y, nm.V1(layout2.getPrimaryHorizontal(layout2.getLineEnd(0)) - layout2.getPrimaryHorizontal(layout2.getLineStart(0)), layout != null ? layout.getPrimaryHorizontal(layout.getLineEnd(0)) - layout.getPrimaryHorizontal(layout.getLineStart(0)) : 0.0f, interpolation) + V1, y, paint);
                break;
            case 5:
                Paint paint2 = (Paint) this.b;
                super.onDraw(canvas);
                q78 q78Var = (q78) obj;
                TextView textView3 = (TextView) getChildAt(q78Var.C0);
                int i2 = q78Var.D0;
                TextView textView4 = i2 != -1 ? (TextView) getChildAt(i2) : null;
                paint2.setColor(textView3.getCurrentTextColor());
                float y2 = ((textView3.getY() + textView3.getHeight()) - textView3.getPaddingBottom()) + nm.M(3.0f);
                Layout layout3 = textView3.getLayout();
                if (layout3 != null) {
                    layout = textView4 != null ? textView4.getLayout() : null;
                    float interpolation2 = layout == null ? 0.0f : i63.f.getInterpolation(q78Var.E0);
                    float V12 = nm.V1(layout3.getPrimaryHorizontal(layout3.getLineStart(0)) + textView3.getX(), layout != null ? layout.getPrimaryHorizontal(layout3.getLineStart(0)) + textView4.getX() : 0.0f, interpolation2);
                    canvas.drawLine(V12, y2, nm.V1(layout3.getPrimaryHorizontal(layout3.getLineEnd(0)) - layout3.getPrimaryHorizontal(layout3.getLineStart(0)), layout != null ? layout.getPrimaryHorizontal(layout.getLineEnd(0)) - layout.getPrimaryHorizontal(layout.getLineStart(0)) : 0.0f, interpolation2) + V12, y2, paint2);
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
                r7 r7Var = (r7) this.c;
                r7Var.b.measure(i, i2);
                lt8 swipeBack = r7Var.b.getSwipeBack();
                View view = (View) this.b;
                if (swipeBack != null) {
                    view.getLayoutParams().width = r7Var.b.getSwipeBack().getChildAt(0).getMeasuredWidth();
                } else {
                    view.getLayoutParams().width = r7Var.b.getMeasuredWidth() - nm.M(16.0f);
                }
                super.onMeasure(i, i2);
                break;
            case 4:
                int size = (View.MeasureSpec.getSize(i) / getChildCount()) - nm.M(8.0f);
                for (int i4 = 0; i4 < getChildCount(); i4++) {
                    TextView textView = (TextView) getChildAt(i4);
                    f = Math.max(f, (nu8.e(textView, textView.getPaint()) / textView.getPaint().getTextSize()) * nm.M(14.0f));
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
                int size2 = (View.MeasureSpec.getSize(i) / getChildCount()) - nm.M(8.0f);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    TextView textView2 = (TextView) getChildAt(i5);
                    f = Math.max(f, (nu8.e(textView2, textView2.getPaint()) / textView2.getPaint().getTextSize()) * nm.M(14.0f));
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
    public f7(r7 r7Var, Context context, View view) {
        super(context);
        this.c = r7Var;
        this.b = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(gvf gvfVar, Context context) {
        super(context);
        this.c = gvfVar;
        this.b = new ec(this, (byte) 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(qze qzeVar, Context context) {
        super(context);
        this.c = qzeVar;
        this.b = new sn(360L, this, i63.h);
    }

    public f7(Activity activity, gkf gkfVar) {
        super(activity);
        this.b = new RectF();
        this.c = gkfVar;
        gkfVar.a(this);
    }

    public f7(Context context) {
        super(context);
        this.c = new int[2];
        this.b = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(q78 q78Var, Context context) {
        super(context);
        this.c = q78Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(Context context, mie mieVar, c08 c08Var) {
        super(context);
        this.b = mieVar;
        this.c = c08Var;
    }
}
