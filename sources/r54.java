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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class r54 extends LinearLayout {
    public final jv6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ y54 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r54(y54 y54Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = y54Var;
        this.h = z;
        this.n = z2;
        this.a = new jv6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(igf.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        y54 y54Var = this.r;
        boolean z = y54Var.h;
        x54 x54Var = y54Var.J;
        for (Map.Entry entry : y54Var.K.entrySet()) {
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
        io ioVar = y54Var.r;
        if (ioVar == null) {
            ioVar = new io(350L, this, k93.h);
            y54Var.r = ioVar;
        }
        float f2 = ioVar.f(false, y54Var.n ? 1.0f : 0.0f);
        int floor = (int) Math.floor(y54Var.N);
        int ceil = (int) Math.ceil(y54Var.N);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, ceil);
        float f3 = y54Var.N - floor;
        RectF rectF3 = this.e;
        cn.Z1(f3, rectF, rectF2, rectF3);
        float l = x54Var != null ? 1.0f - Utilities.l(Math.abs(y54Var.N - ((y54Var.H != null ? 1 : 0) + 1))) : 0.0f;
        float f4 = y54Var.O;
        float f5 = (1.0f - f4) * 4.0f * f4;
        float A = bxb.A(f5, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float B = bxb.B(f5, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - A, rectF3.centerY() - B, rectF3.centerX() + A, rectF3.centerY() + B);
        float M = cn.M(cn.V1(8.0f, 16.0f, l));
        int k = y54Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) bxb.B(l, 0.5f, 1.0f, paint.getAlpha() * f2));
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
            this.f.addRoundRect(rectF3, cn.O(16.0f), cn.O(16.0f), direction);
            paint.setColor(y54Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (x54Var != null) {
            this.f.addCircle(cn.M(15.0f) + x54Var.getLeft(), (x54Var.getBottom() + x54Var.getTop()) / 2.0f, cn.M(15.0f), direction);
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
        jv6 jv6Var;
        TLRPC.StickerSet stickerSet;
        y54 y54Var = this.r;
        v54 v54Var = y54Var.I;
        int i5 = (i4 - i2) / 2;
        if (!this.h) {
            int childCount = (getChildCount() - (!y54Var.c0 ? 1 : 0)) - (!y54Var.e0 ? 1 : 0);
            int paddingLeft = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (cn.M(30.0f) * childCount)) / Math.max(1, childCount - 1));
            int paddingLeft2 = getPaddingLeft();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt((!y54Var.c0 ? 1 : 0) + (!y54Var.e0 ? 1 : 0) + i6);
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
            jv6Var = this.a;
            if (i7 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != v54Var && !y54Var.K.containsKey(childAt2) && childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                boolean z2 = childAt2 instanceof v54;
                Long l = null;
                if (z2) {
                    v54 v54Var2 = (v54) childAt2;
                    Long l2 = v54Var2.a;
                    if (l2 == null) {
                        b84 b84Var = v54Var2.w;
                        if (b84Var == null || (stickerSet = b84Var.b) == null) {
                            l2 = v54Var2.r;
                            if (l2 == null) {
                                TLRPC.Document document = v54Var2.s;
                                if (document != null) {
                                    l = Long.valueOf(document.id);
                                }
                            }
                        } else {
                            l = Long.valueOf(stickerSet.id);
                        }
                    }
                    l = l2;
                } else if (childAt2 instanceof x54) {
                    l = Long.valueOf(((x54) childAt2).h);
                }
                if (y54Var.R && z2) {
                    v54 v54Var3 = (v54) childAt2;
                    if (v54Var3.b) {
                        v54Var3.b = false;
                        childAt2.setScaleX(0.0f);
                        childAt2.setScaleY(0.0f);
                        childAt2.setAlpha(0.0f);
                        childAt2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(yu5.d() ? 0L : 200L).setInterpolator(k93.h).start();
                    }
                }
                if (l != null) {
                    Integer num = (Integer) jv6Var.f(l.longValue());
                    if (num != null && num.intValue() != paddingLeft3 && Math.abs(num.intValue() - paddingLeft3) < cn.M(45.0f)) {
                        childAt2.setTranslationX(num.intValue() - paddingLeft3);
                        childAt2.animate().translationX(0.0f).setDuration(250L).setInterpolator(k93.h).start();
                    }
                    jv6Var.k(l.longValue(), Integer.valueOf(paddingLeft3));
                }
                if ((childAt2 != y54Var.y || y54Var.c0) && (childAt2 != y54Var.H || y54Var.e0)) {
                    paddingLeft3 = hd9.v(3.0f, childAt2.getMeasuredWidth(), paddingLeft3);
                }
            }
            i7++;
        }
        if (v54Var != null) {
            Long l3 = v54Var.a;
            if (getPaddingRight() + v54Var.getMeasuredWidth() + paddingLeft3 <= y54Var.getMeasuredWidth()) {
                int i8 = i3 - i;
                paddingLeft3 = (i8 - getPaddingRight()) - v54Var.getMeasuredWidth();
                v54Var.layout(paddingLeft3, i5 - (v54Var.getMeasuredHeight() / 2), i8 - getPaddingRight(), (v54Var.getMeasuredHeight() / 2) + i5);
            } else {
                v54Var.layout(paddingLeft3, i5 - (v54Var.getMeasuredHeight() / 2), v54Var.getMeasuredWidth() + paddingLeft3, (v54Var.getMeasuredHeight() / 2) + i5);
            }
            if (l3 != null) {
                if (jv6Var.f(l3.longValue()) != null && ((Integer) jv6Var.f(l3.longValue())).intValue() != paddingLeft3) {
                    v54Var.setTranslationX(((Integer) jv6Var.f(l3.longValue())).intValue() - paddingLeft3);
                    v54Var.animate().translationX(0.0f).setDuration(350L).start();
                }
                jv6Var.k(l3.longValue(), Integer.valueOf(paddingLeft3));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v54 v54Var;
        v54 v54Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        y54 y54Var = this.r;
        float f = 0.0f;
        int alpha = paddingRight - ((int) ((y54Var.c0 || (v54Var2 = y54Var.y) == null) ? 0.0f : v54Var2.getAlpha() * cn.M(33.0f)));
        if (!y54Var.e0 && (v54Var = y54Var.H) != null) {
            f = v54Var.getAlpha() * cn.M(33.0f);
        }
        int i3 = alpha - ((int) f);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                i3 = childAt.getMeasuredWidth() + (i4 + 1 < getChildCount() ? cn.M(3.0f) : 0) + i3;
            }
        }
        if (this.h) {
            setMeasuredDimension(Math.max(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        }
    }
}
