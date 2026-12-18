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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m44 extends LinearLayout {
    public final cu6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ t44 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m44(t44 t44Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = t44Var;
        this.h = z;
        this.n = z2;
        this.a = new cu6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(dff.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        t44 t44Var = this.r;
        boolean z = t44Var.h;
        s44 s44Var = t44Var.J;
        for (Map.Entry entry : t44Var.K.entrySet()) {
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
        hn hnVar = t44Var.r;
        if (hnVar == null) {
            hnVar = new hn(350L, this, i83.h);
            t44Var.r = hnVar;
        }
        float e = hnVar.e(false, t44Var.n ? 1.0f : 0.0f);
        int floor = (int) Math.floor(t44Var.N);
        int ceil = (int) Math.ceil(t44Var.N);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, ceil);
        float f2 = t44Var.N - floor;
        RectF rectF3 = this.e;
        cm.Y1(f2, rectF, rectF2, rectF3);
        float l = s44Var != null ? 1.0f - Utilities.l(Math.abs(t44Var.N - ((t44Var.H != null ? 1 : 0) + 1))) : 0.0f;
        float f3 = t44Var.O;
        float f4 = (1.0f - f3) * 4.0f * f3;
        float A = cyb.A(f4, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = cyb.B(f4, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = cm.M(cm.U1(8.0f, 16.0f, l));
        int k = t44Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) cyb.B(l, 0.5f, 1.0f, paint.getAlpha() * e));
        } else {
            paint.setAlpha((int) (paint.getAlpha() * e));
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
            this.f.addRoundRect(rectF3, cm.O(16.0f), cm.O(16.0f), direction);
            paint.setColor(t44Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (s44Var != null) {
            this.f.addCircle(cm.M(15.0f) + s44Var.getLeft(), (s44Var.getBottom() + s44Var.getTop()) / 2.0f, cm.M(15.0f), direction);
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
        cu6 cu6Var;
        TLRPC.StickerSet stickerSet;
        t44 t44Var = this.r;
        q44 q44Var = t44Var.I;
        int i5 = (i4 - i2) / 2;
        if (!this.h) {
            int childCount = (getChildCount() - (!t44Var.c0 ? 1 : 0)) - (!t44Var.e0 ? 1 : 0);
            int paddingLeft = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (cm.M(30.0f) * childCount)) / Math.max(1, childCount - 1));
            int paddingLeft2 = getPaddingLeft();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt((!t44Var.c0 ? 1 : 0) + (!t44Var.e0 ? 1 : 0) + i6);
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
            cu6Var = this.a;
            if (i7 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != q44Var && !t44Var.K.containsKey(childAt2) && childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                boolean z2 = childAt2 instanceof q44;
                Long l = null;
                if (z2) {
                    q44 q44Var2 = (q44) childAt2;
                    Long l2 = q44Var2.a;
                    if (l2 == null) {
                        w64 w64Var = q44Var2.w;
                        if (w64Var == null || (stickerSet = w64Var.b) == null) {
                            l2 = q44Var2.r;
                            if (l2 == null) {
                                TLRPC.Document document = q44Var2.s;
                                if (document != null) {
                                    l = Long.valueOf(document.id);
                                }
                            }
                        } else {
                            l = Long.valueOf(stickerSet.id);
                        }
                    }
                    l = l2;
                } else if (childAt2 instanceof s44) {
                    l = Long.valueOf(((s44) childAt2).h);
                }
                if (t44Var.R && z2) {
                    q44 q44Var3 = (q44) childAt2;
                    if (q44Var3.b) {
                        q44Var3.b = false;
                        childAt2.setScaleX(0.0f);
                        childAt2.setScaleY(0.0f);
                        childAt2.setAlpha(0.0f);
                        childAt2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(vt5.d() ? 0L : 200L).setInterpolator(i83.h).start();
                    }
                }
                if (l != null) {
                    Integer num = (Integer) cu6Var.f(l.longValue());
                    if (num != null && num.intValue() != paddingLeft3 && Math.abs(num.intValue() - paddingLeft3) < cm.M(45.0f)) {
                        childAt2.setTranslationX(num.intValue() - paddingLeft3);
                        childAt2.animate().translationX(0.0f).setDuration(250L).setInterpolator(i83.h).start();
                    }
                    cu6Var.k(l.longValue(), Integer.valueOf(paddingLeft3));
                }
                if ((childAt2 != t44Var.y || t44Var.c0) && (childAt2 != t44Var.H || t44Var.e0)) {
                    paddingLeft3 = le9.w(3.0f, childAt2.getMeasuredWidth(), paddingLeft3);
                }
            }
            i7++;
        }
        if (q44Var != null) {
            Long l3 = q44Var.a;
            if (getPaddingRight() + q44Var.getMeasuredWidth() + paddingLeft3 <= t44Var.getMeasuredWidth()) {
                int i8 = i3 - i;
                paddingLeft3 = (i8 - getPaddingRight()) - q44Var.getMeasuredWidth();
                q44Var.layout(paddingLeft3, i5 - (q44Var.getMeasuredHeight() / 2), i8 - getPaddingRight(), (q44Var.getMeasuredHeight() / 2) + i5);
            } else {
                q44Var.layout(paddingLeft3, i5 - (q44Var.getMeasuredHeight() / 2), q44Var.getMeasuredWidth() + paddingLeft3, (q44Var.getMeasuredHeight() / 2) + i5);
            }
            if (l3 != null) {
                if (cu6Var.f(l3.longValue()) != null && ((Integer) cu6Var.f(l3.longValue())).intValue() != paddingLeft3) {
                    q44Var.setTranslationX(((Integer) cu6Var.f(l3.longValue())).intValue() - paddingLeft3);
                    q44Var.animate().translationX(0.0f).setDuration(350L).start();
                }
                cu6Var.k(l3.longValue(), Integer.valueOf(paddingLeft3));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        q44 q44Var;
        q44 q44Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        t44 t44Var = this.r;
        float f = 0.0f;
        int alpha = paddingRight - ((int) ((t44Var.c0 || (q44Var2 = t44Var.y) == null) ? 0.0f : q44Var2.getAlpha() * cm.M(33.0f)));
        if (!t44Var.e0 && (q44Var = t44Var.H) != null) {
            f = q44Var.getAlpha() * cm.M(33.0f);
        }
        int i3 = alpha - ((int) f);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                i3 = childAt.getMeasuredWidth() + (i4 + 1 < getChildCount() ? cm.M(3.0f) : 0) + i3;
            }
        }
        if (this.h) {
            setMeasuredDimension(Math.max(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        }
    }
}
