// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import java.util.Map;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bz3 extends LinearLayout {
    public final xj6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ hz3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz3(hz3 hz3Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = hz3Var;
        this.h = z;
        this.n = z2;
        this.a = new xj6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(s3i.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        hz3 hz3Var = this.r;
        boolean z = hz3Var.h;
        gz3 gz3Var = hz3Var.J;
        for (Map.Entry entry : hz3Var.K.entrySet()) {
            View view = (View) entry.getKey();
            if (view != null) {
                Rect rect = (Rect) entry.getValue();
                canvas.save();
                canvas.translate(rect.left, rect.top);
                canvas.scale(view.getScaleX(), view.getScaleY(), rect.width() / 2.0f, rect.height() / 2.0f);
                view.draw(canvas);
                canvas.restore();
            }
        }
        un unVar = hz3Var.r;
        if (unVar == null) {
            unVar = new un(350L, this, q33.h);
            hz3Var.r = unVar;
        }
        float f2 = unVar.f(false, hz3Var.n ? 1.0f : 0.0f);
        int floor = (int) Math.floor(hz3Var.N);
        int ceil = (int) Math.ceil(hz3Var.N);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, ceil);
        float f3 = hz3Var.N - floor;
        RectF rectF3 = this.e;
        pm.Z1(f3, rectF, rectF2, rectF3);
        float l = gz3Var != null ? 1.0f - Utilities.l(Math.abs(hz3Var.N - ((hz3Var.H != null ? 1 : 0) + 1))) : 0.0f;
        float f4 = hz3Var.O;
        float f5 = (1.0f - f4) * 4.0f * f4;
        float z2 = dja.z(f5, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float A = dja.A(f5, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - z2, rectF3.centerY() - A, rectF3.centerX() + z2, rectF3.centerY() + A);
        float M = pm.M(pm.V1(8.0f, 16.0f, l));
        int k = hz3Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) dja.A(l, 0.5f, 1.0f, paint.getAlpha() * f2));
        } else {
            paint.setAlpha((int) (paint.getAlpha() * f2));
        }
        this.f.rewind();
        Path path = this.f;
        if (this.n) {
            float height = rectF3.height() / 2.0f;
            M = rectF3.height() / 2.0f;
            f = height;
        } else {
            f = M;
        }
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF3, f, M, direction);
        canvas.drawPath(this.f, paint);
        if (z) {
            this.f.rewind();
            a(rectF3, 1);
            this.f.addRoundRect(rectF3, pm.O(16.0f), pm.O(16.0f), direction);
            paint.setColor(hz3Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (gz3Var != null) {
            this.f.addCircle(pm.M(15.0f) + gz3Var.getLeft(), (gz3Var.getBottom() + gz3Var.getTop()) / 2.0f, pm.M(15.0f), direction);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.r.J) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipPath(this.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xj6 xj6Var;
        uzc uzcVar;
        hz3 hz3Var = this.r;
        ez3 ez3Var = hz3Var.I;
        int i5 = (i4 - i2) / 2;
        if (!this.h) {
            int childCount = (getChildCount() - (!hz3Var.c0 ? 1 : 0)) - (!hz3Var.e0 ? 1 : 0);
            int paddingLeft = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (pm.M(30.0f) * childCount)) / Math.max(1, childCount - 1));
            int paddingLeft2 = getPaddingLeft();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt((!hz3Var.c0 ? 1 : 0) + (!hz3Var.e0 ? 1 : 0) + i6);
                if (childAt != null) {
                    childAt.layout(paddingLeft2, i5 - (childAt.getMeasuredHeight() / 2), childAt.getMeasuredWidth() + paddingLeft2, (childAt.getMeasuredHeight() / 2) + i5);
                    paddingLeft2 = childAt.getMeasuredWidth() + paddingLeft + paddingLeft2;
                }
            }
            return;
        }
        int paddingLeft3 = getPaddingLeft();
        int i7 = 0;
        while (true) {
            int childCount2 = getChildCount();
            xj6Var = this.a;
            if (i7 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != ez3Var && !hz3Var.K.containsKey(childAt2) && childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                boolean z2 = childAt2 instanceof ez3;
                Long l = null;
                if (z2) {
                    ez3 ez3Var2 = (ez3) childAt2;
                    Long l2 = ez3Var2.a;
                    if (l2 == null) {
                        x04 x04Var = ez3Var2.w;
                        if (x04Var == null || (uzcVar = x04Var.b) == null) {
                            l2 = ez3Var2.r;
                            if (l2 == null) {
                                dsb dsbVar = ez3Var2.s;
                                if (dsbVar != null) {
                                    l = Long.valueOf(dsbVar.id);
                                }
                            }
                        } else {
                            l = Long.valueOf(uzcVar.id);
                        }
                    }
                    l = l2;
                } else if (childAt2 instanceof gz3) {
                    l = Long.valueOf(((gz3) childAt2).h);
                }
                if (hz3Var.R && z2) {
                    ez3 ez3Var3 = (ez3) childAt2;
                    if (ez3Var3.b) {
                        ez3Var3.b = false;
                        childAt2.setScaleX(0.0f);
                        childAt2.setScaleY(0.0f);
                        childAt2.setAlpha(0.0f);
                        childAt2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(ek5.d() ? 0L : 200L).setInterpolator(q33.h).start();
                    }
                }
                if (l != null) {
                    Integer num = (Integer) xj6Var.f(l.longValue());
                    if (num != null && num.intValue() != paddingLeft3 && Math.abs(num.intValue() - paddingLeft3) < pm.M(45.0f)) {
                        childAt2.setTranslationX(num.intValue() - paddingLeft3);
                        childAt2.animate().translationX(0.0f).setDuration(250L).setInterpolator(q33.h).start();
                    }
                    xj6Var.k(l.longValue(), Integer.valueOf(paddingLeft3));
                }
                if ((childAt2 != hz3Var.y || hz3Var.c0) && (childAt2 != hz3Var.H || hz3Var.e0)) {
                    paddingLeft3 = s98.u(3.0f, childAt2.getMeasuredWidth(), paddingLeft3);
                }
            }
            i7++;
        }
        if (ez3Var != null) {
            Long l3 = ez3Var.a;
            if (getPaddingRight() + ez3Var.getMeasuredWidth() + paddingLeft3 <= hz3Var.getMeasuredWidth()) {
                int i8 = i3 - i;
                paddingLeft3 = (i8 - getPaddingRight()) - ez3Var.getMeasuredWidth();
                ez3Var.layout(paddingLeft3, i5 - (ez3Var.getMeasuredHeight() / 2), i8 - getPaddingRight(), (ez3Var.getMeasuredHeight() / 2) + i5);
            } else {
                ez3Var.layout(paddingLeft3, i5 - (ez3Var.getMeasuredHeight() / 2), ez3Var.getMeasuredWidth() + paddingLeft3, (ez3Var.getMeasuredHeight() / 2) + i5);
            }
            if (l3 != null) {
                if (xj6Var.f(l3.longValue()) != null && ((Integer) xj6Var.f(l3.longValue())).intValue() != paddingLeft3) {
                    ez3Var.setTranslationX(((Integer) xj6Var.f(l3.longValue())).intValue() - paddingLeft3);
                    ez3Var.animate().translationX(0.0f).setDuration(350L).start();
                }
                xj6Var.k(l3.longValue(), Integer.valueOf(paddingLeft3));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ez3 ez3Var;
        ez3 ez3Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        hz3 hz3Var = this.r;
        float f = 0.0f;
        int alpha = paddingRight - ((int) ((hz3Var.c0 || (ez3Var2 = hz3Var.y) == null) ? 0.0f : ez3Var2.getAlpha() * pm.M(33.0f)));
        if (!hz3Var.e0 && (ez3Var = hz3Var.H) != null) {
            f = ez3Var.getAlpha() * pm.M(33.0f);
        }
        int i3 = alpha - ((int) f);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                i3 = childAt.getMeasuredWidth() + (i4 + 1 < getChildCount() ? pm.M(3.0f) : 0) + i3;
            }
        }
        if (this.h) {
            setMeasuredDimension(Math.max(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        }
    }
}
