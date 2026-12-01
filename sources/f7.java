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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f7 extends LinearLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(z16 z16Var, Context context) {
        super(context);
        this.c = z16Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStrokeWidth(gl.M(2.0f));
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
                ((spb) this.b).e(canvas, ((ou7) obj).getX() - gl.M(50.0f), getHeight() / 2.0f);
                break;
            case 2:
                RectF rectF = (RectF) this.b;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                noc nocVar = (noc) obj;
                nocVar.d(getX(), getY());
                canvas.drawRoundRect(rectF, gl.M(20.0f), gl.M(20.0f), nocVar.b());
                super.dispatchDraw(canvas);
                break;
            case 6:
                canvas.save();
                n6c n6cVar = (n6c) obj;
                float d = ((lm) this.b).d(n6cVar.y);
                if (d > 0.0f) {
                    if (n6cVar.c == null) {
                        n6cVar.c = new pha(this);
                    }
                    canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
                    n6cVar.c.a(canvas, d);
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
                        List j = gl.j();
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
                getViewTreeObserver().addOnPreDrawListener((rs1) this.b);
                getViewTreeObserver().addOnWindowFocusChangeListener(((nzc) this.c).L);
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
                getViewTreeObserver().removeOnPreDrawListener((rs1) this.b);
                getViewTreeObserver().removeOnWindowFocusChangeListener(((nzc) this.c).L);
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
                z16 z16Var = (z16) obj;
                TextView textView = (TextView) getChildAt(z16Var.W0);
                int i = z16Var.X0;
                TextView textView2 = i != -1 ? (TextView) getChildAt(i) : null;
                paint.setColor(textView.getCurrentTextColor());
                float y = ((textView.getY() + textView.getHeight()) - textView.getPaddingBottom()) + gl.M(3.0f);
                Layout layout2 = textView.getLayout();
                layout = textView2 != null ? textView2.getLayout() : null;
                float interpolation = layout == null ? 0.0f : q53.f.getInterpolation(z16Var.Y0);
                float S1 = gl.S1(layout2.getPrimaryHorizontal(layout2.getLineStart(0)) + textView.getX(), textView2 != null ? layout.getPrimaryHorizontal(layout2.getLineStart(0)) + textView2.getX() : 0.0f, interpolation);
                canvas.drawLine(S1, y, gl.S1(layout2.getPrimaryHorizontal(layout2.getLineEnd(0)) - layout2.getPrimaryHorizontal(layout2.getLineStart(0)), layout != null ? layout.getPrimaryHorizontal(layout.getLineEnd(0)) - layout.getPrimaryHorizontal(layout.getLineStart(0)) : 0.0f, interpolation) + S1, y, paint);
                break;
            case 5:
                Paint paint2 = (Paint) this.b;
                super.onDraw(canvas);
                l18 l18Var = (l18) obj;
                TextView textView3 = (TextView) getChildAt(l18Var.O0);
                int i2 = l18Var.P0;
                TextView textView4 = i2 != -1 ? (TextView) getChildAt(i2) : null;
                paint2.setColor(textView3.getCurrentTextColor());
                float y2 = ((textView3.getY() + textView3.getHeight()) - textView3.getPaddingBottom()) + gl.M(3.0f);
                Layout layout3 = textView3.getLayout();
                if (layout3 != null) {
                    layout = textView4 != null ? textView4.getLayout() : null;
                    float interpolation2 = layout == null ? 0.0f : q53.f.getInterpolation(l18Var.Q0);
                    float S12 = gl.S1(layout3.getPrimaryHorizontal(layout3.getLineStart(0)) + textView3.getX(), layout != null ? layout.getPrimaryHorizontal(layout3.getLineStart(0)) + textView4.getX() : 0.0f, interpolation2);
                    canvas.drawLine(S12, y2, gl.S1(layout3.getPrimaryHorizontal(layout3.getLineEnd(0)) - layout3.getPrimaryHorizontal(layout3.getLineStart(0)), layout != null ? layout.getPrimaryHorizontal(layout.getLineEnd(0)) - layout.getPrimaryHorizontal(layout.getLineStart(0)) : 0.0f, interpolation2) + S12, y2, paint2);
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
        switch (this.a) {
            case 0:
                r7 r7Var = (r7) this.c;
                r7Var.b.measure(i, i2);
                wn8 swipeBack = r7Var.b.getSwipeBack();
                View view = (View) this.b;
                if (swipeBack != null) {
                    view.getLayoutParams().width = r7Var.b.getSwipeBack().getChildAt(0).getMeasuredWidth();
                } else {
                    view.getLayoutParams().width = r7Var.b.getMeasuredWidth() - gl.M(16.0f);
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
    public f7(nzc nzcVar, Context context) {
        super(context);
        this.c = nzcVar;
        this.b = new rs1(this, (byte) 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(n6c n6cVar, Context context) {
        super(context);
        this.c = n6cVar;
        this.b = new lm(360L, this, q53.h);
    }

    public f7(Activity activity, noc nocVar) {
        super(activity);
        this.b = new RectF();
        this.c = nocVar;
        nocVar.a(this);
    }

    public f7(Context context) {
        super(context);
        this.c = new int[2];
        this.b = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(l18 l18Var, Context context) {
        super(context);
        this.c = l18Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(Context context, spb spbVar, ou7 ou7Var) {
        super(context);
        this.b = spbVar;
        this.c = ou7Var;
    }
}
