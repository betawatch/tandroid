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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j24 extends LinearLayout {
    public final xo6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ q24 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j24(q24 q24Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = q24Var;
        this.h = z;
        this.n = z2;
        this.a = new xo6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(trh.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        q24 q24Var = this.r;
        boolean z = q24Var.h;
        p24 p24Var = q24Var.J;
        for (Map.Entry entry : q24Var.K.entrySet()) {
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
        sn snVar = q24Var.r;
        if (snVar == null) {
            snVar = new sn(350L, this, h63.h);
            q24Var.r = snVar;
        }
        float f2 = snVar.f(false, q24Var.n ? 1.0f : 0.0f);
        int floor = (int) Math.floor(q24Var.N);
        int ceil = (int) Math.ceil(q24Var.N);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, ceil);
        float f3 = q24Var.N - floor;
        RectF rectF3 = this.e;
        nm.Z1(f3, rectF, rectF2, rectF3);
        float l = p24Var != null ? 1.0f - Utilities.l(Math.abs(q24Var.N - ((q24Var.H != null ? 1 : 0) + 1))) : 0.0f;
        float f4 = q24Var.O;
        float f5 = (1.0f - f4) * 4.0f * f4;
        float A = emb.A(f5, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = emb.B(f5, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = nm.M(nm.V1(8.0f, 16.0f, l));
        int k = q24Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) emb.B(l, 0.5f, 1.0f, paint.getAlpha() * f2));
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
            this.f.addRoundRect(rectF3, nm.O(16.0f), nm.O(16.0f), direction);
            paint.setColor(q24Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (p24Var != null) {
            this.f.addCircle(nm.M(15.0f) + p24Var.getLeft(), (p24Var.getBottom() + p24Var.getTop()) / 2.0f, nm.M(15.0f), direction);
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
        xo6 xo6Var;
        TLRPC.StickerSet stickerSet;
        q24 q24Var = this.r;
        n24 n24Var = q24Var.I;
        int i5 = (i4 - i2) / 2;
        if (!this.h) {
            int childCount = (getChildCount() - (!q24Var.c0 ? 1 : 0)) - (!q24Var.e0 ? 1 : 0);
            int paddingLeft = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (nm.M(30.0f) * childCount)) / Math.max(1, childCount - 1));
            int paddingLeft2 = getPaddingLeft();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt((!q24Var.c0 ? 1 : 0) + (!q24Var.e0 ? 1 : 0) + i6);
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
            xo6Var = this.a;
            if (i7 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != n24Var && !q24Var.K.containsKey(childAt2) && childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                boolean z2 = childAt2 instanceof n24;
                Long l = null;
                if (z2) {
                    n24 n24Var2 = (n24) childAt2;
                    Long l2 = n24Var2.a;
                    if (l2 == null) {
                        i44 i44Var = n24Var2.w;
                        if (i44Var == null || (stickerSet = i44Var.b) == null) {
                            l2 = n24Var2.r;
                            if (l2 == null) {
                                TLRPC.Document document = n24Var2.s;
                                if (document != null) {
                                    l = Long.valueOf(document.id);
                                }
                            }
                        } else {
                            l = Long.valueOf(stickerSet.id);
                        }
                    }
                    l = l2;
                } else if (childAt2 instanceof p24) {
                    l = Long.valueOf(((p24) childAt2).h);
                }
                if (q24Var.R && z2) {
                    n24 n24Var3 = (n24) childAt2;
                    if (n24Var3.b) {
                        n24Var3.b = false;
                        childAt2.setScaleX(0.0f);
                        childAt2.setScaleY(0.0f);
                        childAt2.setAlpha(0.0f);
                        childAt2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(ep5.d() ? 0L : 200L).setInterpolator(h63.h).start();
                    }
                }
                if (l != null) {
                    Integer num = (Integer) xo6Var.f(l.longValue());
                    if (num != null && num.intValue() != paddingLeft3 && Math.abs(num.intValue() - paddingLeft3) < nm.M(45.0f)) {
                        childAt2.setTranslationX(num.intValue() - paddingLeft3);
                        childAt2.animate().translationX(0.0f).setDuration(250L).setInterpolator(h63.h).start();
                    }
                    xo6Var.k(l.longValue(), Integer.valueOf(paddingLeft3));
                }
                if ((childAt2 != q24Var.y || q24Var.c0) && (childAt2 != q24Var.H || q24Var.e0)) {
                    paddingLeft3 = g59.v(3.0f, childAt2.getMeasuredWidth(), paddingLeft3);
                }
            }
            i7++;
        }
        if (n24Var != null) {
            Long l3 = n24Var.a;
            if (getPaddingRight() + n24Var.getMeasuredWidth() + paddingLeft3 <= q24Var.getMeasuredWidth()) {
                int i8 = i3 - i;
                paddingLeft3 = (i8 - getPaddingRight()) - n24Var.getMeasuredWidth();
                n24Var.layout(paddingLeft3, i5 - (n24Var.getMeasuredHeight() / 2), i8 - getPaddingRight(), (n24Var.getMeasuredHeight() / 2) + i5);
            } else {
                n24Var.layout(paddingLeft3, i5 - (n24Var.getMeasuredHeight() / 2), n24Var.getMeasuredWidth() + paddingLeft3, (n24Var.getMeasuredHeight() / 2) + i5);
            }
            if (l3 != null) {
                if (xo6Var.f(l3.longValue()) != null && ((Integer) xo6Var.f(l3.longValue())).intValue() != paddingLeft3) {
                    n24Var.setTranslationX(((Integer) xo6Var.f(l3.longValue())).intValue() - paddingLeft3);
                    n24Var.animate().translationX(0.0f).setDuration(350L).start();
                }
                xo6Var.k(l3.longValue(), Integer.valueOf(paddingLeft3));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        n24 n24Var;
        n24 n24Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        q24 q24Var = this.r;
        float f = 0.0f;
        int alpha = paddingRight - ((int) ((q24Var.c0 || (n24Var2 = q24Var.y) == null) ? 0.0f : n24Var2.getAlpha() * nm.M(33.0f)));
        if (!q24Var.e0 && (n24Var = q24Var.H) != null) {
            f = n24Var.getAlpha() * nm.M(33.0f);
        }
        int i3 = alpha - ((int) f);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                i3 = childAt.getMeasuredWidth() + (i4 + 1 < getChildCount() ? nm.M(3.0f) : 0) + i3;
            }
        }
        if (this.h) {
            setMeasuredDimension(Math.max(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        }
    }
}
