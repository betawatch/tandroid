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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class u04 extends LinearLayout {
    public final bm6 a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public final RectF e;
    private final Path f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ b14 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(b14 b14Var, Context context, boolean z, boolean z2) {
        super(context);
        this.r = b14Var;
        this.h = z;
        this.n = z2;
        this.a = new bm6();
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f = new Path();
    }

    public final void a(RectF rectF, int i) {
        View childAt = getChildAt(yze.b(i, 0, getChildCount() - 1));
        if (childAt == null) {
            return;
        }
        rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        rectF.set(rectF.centerX() - (childAt.getScaleX() * (rectF.width() / 2.0f)), rectF.centerY() - (childAt.getScaleY() * (rectF.height() / 2.0f)), (childAt.getScaleX() * (rectF.width() / 2.0f)) + rectF.centerX(), (childAt.getScaleY() * (rectF.height() / 2.0f)) + rectF.centerY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        b14 b14Var = this.r;
        boolean z = b14Var.h;
        a14 a14Var = b14Var.G;
        for (Map.Entry entry : b14Var.H.entrySet()) {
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
        um umVar = b14Var.r;
        if (umVar == null) {
            umVar = new um(350L, this, k63.h);
            b14Var.r = umVar;
        }
        float e = umVar.e(false, b14Var.n ? 1.0f : 0.0f);
        int floor = (int) Math.floor(b14Var.K);
        int ceil = (int) Math.ceil(b14Var.K);
        RectF rectF = this.c;
        a(rectF, floor);
        RectF rectF2 = this.d;
        a(rectF2, ceil);
        float f2 = b14Var.K - floor;
        RectF rectF3 = this.e;
        pl.X1(f2, rectF, rectF2, rectF3);
        float l = a14Var != null ? 1.0f - Utilities.l(Math.abs(b14Var.K - ((b14Var.E != null ? 1 : 0) + 1))) : 0.0f;
        float f3 = b14Var.L;
        float f4 = (1.0f - f3) * 4.0f * f3;
        float f5 = zzb.f(f4, 0.3f, 1.0f, rectF3.width() / 2.0f);
        float z2 = zzb.z(f4, 0.05f, 1.0f, rectF3.height() / 2.0f);
        rectF3.set(rectF3.centerX() - f5, rectF3.centerY() - z2, rectF3.centerX() + f5, rectF3.centerY() + z2);
        float M = pl.M(pl.T1(8.0f, 16.0f, l));
        int k = b14Var.k();
        Paint paint = this.b;
        paint.setColor(k);
        if (z) {
            paint.setAlpha((int) zzb.z(l, 0.5f, 1.0f, paint.getAlpha() * e));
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
            this.f.addRoundRect(rectF3, pl.O(16.0f), pl.O(16.0f), direction);
            paint.setColor(b14Var.k());
            paint.setAlpha((int) (paint.getAlpha() * 0.5f));
            canvas.drawPath(this.f, paint);
        }
        if (a14Var != null) {
            this.f.addCircle(pl.M(15.0f) + a14Var.getLeft(), (a14Var.getBottom() + a14Var.getTop()) / 2.0f, pl.M(15.0f), direction);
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
        bm6 bm6Var;
        TLRPC.StickerSet stickerSet;
        b14 b14Var = this.r;
        y04 y04Var = b14Var.F;
        int i5 = (i4 - i2) / 2;
        if (!this.h) {
            int childCount = (getChildCount() - (!b14Var.W ? 1 : 0)) - (!b14Var.b0 ? 1 : 0);
            int paddingLeft = (int) (((((i3 - i) - getPaddingLeft()) - getPaddingRight()) - (pl.M(30.0f) * childCount)) / Math.max(1, childCount - 1));
            int paddingLeft2 = getPaddingLeft();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt((!b14Var.W ? 1 : 0) + (!b14Var.b0 ? 1 : 0) + i6);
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
            bm6Var = this.a;
            if (i7 >= childCount2) {
                break;
            }
            View childAt2 = getChildAt(i7);
            if (childAt2 != y04Var && !b14Var.H.containsKey(childAt2) && childAt2 != null) {
                childAt2.layout(paddingLeft3, i5 - (childAt2.getMeasuredHeight() / 2), childAt2.getMeasuredWidth() + paddingLeft3, (childAt2.getMeasuredHeight() / 2) + i5);
                boolean z2 = childAt2 instanceof y04;
                Long l = null;
                if (z2) {
                    y04 y04Var2 = (y04) childAt2;
                    Long l2 = y04Var2.a;
                    if (l2 == null) {
                        g34 g34Var = y04Var2.w;
                        if (g34Var == null || (stickerSet = g34Var.b) == null) {
                            l2 = y04Var2.r;
                            if (l2 == null) {
                                TLRPC.Document document = y04Var2.s;
                                if (document != null) {
                                    l = Long.valueOf(document.id);
                                }
                            }
                        } else {
                            l = Long.valueOf(stickerSet.id);
                        }
                    }
                    l = l2;
                } else if (childAt2 instanceof a14) {
                    l = Long.valueOf(((a14) childAt2).h);
                }
                if (b14Var.O && z2) {
                    y04 y04Var3 = (y04) childAt2;
                    if (y04Var3.b) {
                        y04Var3.b = false;
                        childAt2.setScaleX(0.0f);
                        childAt2.setScaleY(0.0f);
                        childAt2.setAlpha(0.0f);
                        childAt2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(nm5.d() ? 0L : 200L).setInterpolator(k63.h).start();
                    }
                }
                if (l != null) {
                    Integer num = (Integer) bm6Var.f(l.longValue());
                    if (num != null && num.intValue() != paddingLeft3 && Math.abs(num.intValue() - paddingLeft3) < pl.M(45.0f)) {
                        childAt2.setTranslationX(num.intValue() - paddingLeft3);
                        childAt2.animate().translationX(0.0f).setDuration(250L).setInterpolator(k63.h).start();
                    }
                    bm6Var.k(l.longValue(), Integer.valueOf(paddingLeft3));
                }
                if ((childAt2 != b14Var.y || b14Var.W) && (childAt2 != b14Var.E || b14Var.b0)) {
                    paddingLeft3 = ep9.v(3.0f, childAt2.getMeasuredWidth(), paddingLeft3);
                }
            }
            i7++;
        }
        if (y04Var != null) {
            Long l3 = y04Var.a;
            if (getPaddingRight() + y04Var.getMeasuredWidth() + paddingLeft3 <= b14Var.getMeasuredWidth()) {
                int i8 = i3 - i;
                paddingLeft3 = (i8 - getPaddingRight()) - y04Var.getMeasuredWidth();
                y04Var.layout(paddingLeft3, i5 - (y04Var.getMeasuredHeight() / 2), i8 - getPaddingRight(), (y04Var.getMeasuredHeight() / 2) + i5);
            } else {
                y04Var.layout(paddingLeft3, i5 - (y04Var.getMeasuredHeight() / 2), y04Var.getMeasuredWidth() + paddingLeft3, (y04Var.getMeasuredHeight() / 2) + i5);
            }
            if (l3 != null) {
                if (bm6Var.f(l3.longValue()) != null && ((Integer) bm6Var.f(l3.longValue())).intValue() != paddingLeft3) {
                    y04Var.setTranslationX(((Integer) bm6Var.f(l3.longValue())).intValue() - paddingLeft3);
                    y04Var.animate().translationX(0.0f).setDuration(350L).start();
                }
                bm6Var.k(l3.longValue(), Integer.valueOf(paddingLeft3));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        y04 y04Var;
        y04 y04Var2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        b14 b14Var = this.r;
        float f = 0.0f;
        int alpha = paddingRight - ((int) ((b14Var.W || (y04Var2 = b14Var.y) == null) ? 0.0f : y04Var2.getAlpha() * pl.M(33.0f)));
        if (!b14Var.b0 && (y04Var = b14Var.E) != null) {
            f = y04Var.getAlpha() * pl.M(33.0f);
        }
        int i3 = alpha - ((int) f);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null) {
                childAt.measure(-2047483649, i2);
                i3 = childAt.getMeasuredWidth() + (i4 + 1 < getChildCount() ? pl.M(3.0f) : 0) + i3;
            }
        }
        if (this.h) {
            setMeasuredDimension(Math.max(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getSize(i2));
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        }
    }
}
