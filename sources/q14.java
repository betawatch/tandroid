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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q14 extends LinearLayout {
    public final to6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ x14 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q14(x14 x14Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = x14Var;
        this.h = z;
        this.n = z2;
        this.a = new to6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(m4f.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        x14 x14Var = this.r;
        boolean z = x14Var.h;
        w14 w14Var = x14Var.G;
        for (Map.Entry entry : x14Var.H.entrySet()) {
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
        gn gnVar = x14Var.r;
        if (gnVar == null) {
            gnVar = new gn(350L, this, f73.h);
            x14Var.r = gnVar;
        }
        float e = gnVar.e(false, x14Var.n ? 1.0f : 0.0f);
        int floor = (int) Math.floor(x14Var.K);
        int ceil = (int) Math.ceil(x14Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, ceil);
        float f2 = x14Var.K - floor;
        RectF rectF3 = this.e;
        bm.Y1(f2, rectF, rectF2, rectF3);
        float l = w14Var != null ? 1.0f - Utilities.l(Math.abs(x14Var.K - ((x14Var.E != null ? 1 : 0) + 1))) : 0.0f;
        float f3 = x14Var.L;
        float f4 = (1.0f - f3) * 4.0f * f3;
        float f5 = j4c.f(f4, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float z2 = j4c.z(f4, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - f5, rectF3.centerY() - z2, rectF3.centerX() + f5, rectF3.centerY() + z2);
        float M = bm.M(bm.U1(8.0f, 16.0f, l));
        int k = x14Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) j4c.z(l, 0.5f, 1.0f, paint.getAlpha() * e));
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
            this.f.addRoundRect(rectF3, bm.O(16.0f), bm.O(16.0f), direction);
            paint.setColor(x14Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (w14Var != null) {
            this.f.addCircle(bm.M(15.0f) + w14Var.getLeft(), (w14Var.getBottom() + w14Var.getTop()) / 2.0f, bm.M(15.0f), direction);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.r.G) {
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
        to6 to6Var;
        TLRPC.StickerSet stickerSet;
        x14 x14Var = this.r;
        u14 u14Var = x14Var.F;
        int i5 = (i4 - i2) / 2;
        if (!this.h) {
            int childCount = (getChildCount() - (!x14Var.W ? 1 : 0)) - (!x14Var.b0 ? 1 : 0);
            int paddingLeft = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (bm.M(30.0f) * childCount)) / Math.max(1, childCount - 1));
            int paddingLeft2 = getPaddingLeft();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt((!x14Var.W ? 1 : 0) + (!x14Var.b0 ? 1 : 0) + i6);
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
            to6Var = this.a;
            if (i7 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != u14Var && !x14Var.H.containsKey(childAt2) && childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                boolean z2 = childAt2 instanceof u14;
                Long l = null;
                if (z2) {
                    u14 u14Var2 = (u14) childAt2;
                    Long l2 = u14Var2.a;
                    if (l2 == null) {
                        c44 c44Var = u14Var2.w;
                        if (c44Var == null || (stickerSet = c44Var.b) == null) {
                            l2 = u14Var2.r;
                            if (l2 == null) {
                                TLRPC.Document document = u14Var2.s;
                                if (document != null) {
                                    l = Long.valueOf(document.id);
                                }
                            }
                        } else {
                            l = Long.valueOf(stickerSet.id);
                        }
                    }
                    l = l2;
                } else if (childAt2 instanceof w14) {
                    l = Long.valueOf(((w14) childAt2).h);
                }
                if (x14Var.O && z2) {
                    u14 u14Var3 = (u14) childAt2;
                    if (u14Var3.b) {
                        u14Var3.b = false;
                        childAt2.setScaleX(0.0f);
                        childAt2.setScaleY(0.0f);
                        childAt2.setAlpha(0.0f);
                        childAt2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(ap5.d() ? 0L : 200L).setInterpolator(f73.h).start();
                    }
                }
                if (l != null) {
                    Integer num = (Integer) to6Var.f(l.longValue());
                    if (num != null && num.intValue() != paddingLeft3 && Math.abs(num.intValue() - paddingLeft3) < bm.M(45.0f)) {
                        childAt2.setTranslationX(num.intValue() - paddingLeft3);
                        childAt2.animate().translationX(0.0f).setDuration(250L).setInterpolator(f73.h).start();
                    }
                    to6Var.k(l.longValue(), Integer.valueOf(paddingLeft3));
                }
                if ((childAt2 != x14Var.y || x14Var.W) && (childAt2 != x14Var.E || x14Var.b0)) {
                    paddingLeft3 = ps9.v(3.0f, childAt2.getMeasuredWidth(), paddingLeft3);
                }
            }
            i7++;
        }
        if (u14Var != null) {
            Long l3 = u14Var.a;
            if (getPaddingRight() + u14Var.getMeasuredWidth() + paddingLeft3 <= x14Var.getMeasuredWidth()) {
                int i8 = i3 - i;
                paddingLeft3 = (i8 - getPaddingRight()) - u14Var.getMeasuredWidth();
                u14Var.layout(paddingLeft3, i5 - (u14Var.getMeasuredHeight() / 2), i8 - getPaddingRight(), (u14Var.getMeasuredHeight() / 2) + i5);
            } else {
                u14Var.layout(paddingLeft3, i5 - (u14Var.getMeasuredHeight() / 2), u14Var.getMeasuredWidth() + paddingLeft3, (u14Var.getMeasuredHeight() / 2) + i5);
            }
            if (l3 != null) {
                if (to6Var.f(l3.longValue()) != null && ((Integer) to6Var.f(l3.longValue())).intValue() != paddingLeft3) {
                    u14Var.setTranslationX(((Integer) to6Var.f(l3.longValue())).intValue() - paddingLeft3);
                    u14Var.animate().translationX(0.0f).setDuration(350L).start();
                }
                to6Var.k(l3.longValue(), Integer.valueOf(paddingLeft3));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        u14 u14Var;
        u14 u14Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        x14 x14Var = this.r;
        float f = 0.0f;
        int alpha = paddingRight - ((int) ((x14Var.W || (u14Var2 = x14Var.y) == null) ? 0.0f : u14Var2.getAlpha() * bm.M(33.0f)));
        if (!x14Var.b0 && (u14Var = x14Var.E) != null) {
            f = u14Var.getAlpha() * bm.M(33.0f);
        }
        int i3 = alpha - ((int) f);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                i3 = childAt.getMeasuredWidth() + (i4 + 1 < getChildCount() ? bm.M(3.0f) : 0) + i3;
            }
        }
        if (this.h) {
            setMeasuredDimension(Math.max(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        }
    }
}
