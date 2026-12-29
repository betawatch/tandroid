// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jt0 extends View {
    public final in0 a;
    public final TextPaint b;
    public final TextPaint c;
    public final RectF d;
    public final RectF e;
    public StaticLayout f;
    public StaticLayout h;
    public float n;
    public float r;
    public float s;
    public final /* synthetic */ kt0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt0(kt0 kt0Var, Context context, di0 di0Var) {
        super(context);
        this.w = kt0Var;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.c = textPaint2;
        this.d = new RectF();
        this.e = new RectF();
        this.s = 1.0f;
        in0 c = di0Var.c.c(this, null, false);
        this.a = c;
        c.s(nm.M(23.0f));
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(16.0f));
        textPaint2.setTextSize(nm.M(13.0f));
        setOnClickListener(new j1(this, (byte) 23));
    }

    public static void a(Canvas canvas, View view, RectF rectF, float f, float f2, float f3) {
        if (view == null || rectF.isEmpty() || f2 <= 0.0f) {
            return;
        }
        canvas.saveLayerAlpha((rectF.left + f) - rectF.width(), (rectF.top + 0.0f) - rectF.height(), rectF.width() + rectF.right + f, rectF.height() + rectF.bottom + 0.0f, (int) (f2 * 255.0f));
        canvas.translate(rectF.left + f, rectF.top + 0.0f);
        canvas.scale(f3, f3, rectF.width() / 2.0f, rectF.height() / 2.0f);
        view.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        gva gvaVar;
        gva gvaVar2;
        gva gvaVar3;
        kt0 kt0Var = this.w;
        gvaVar = ((e) kt0Var).simpleActionBar;
        View backButton = gvaVar.getBackButton();
        if (backButton == null || this.f == null) {
            return;
        }
        gvaVar2 = ((e) kt0Var).simpleActionBar;
        if (gvaVar2.getHeight() != 0) {
            gvaVar3 = ((e) kt0Var).simpleActionBar;
            float height = (backButton.getHeight() / 2.0f) + backButton.getY() + gvaVar3.getTop();
            float height2 = backButton.getHeight();
            float max = (Math.max(this.n, this.r) + nm.M(36.0f)) / 2.0f;
            float f = height2 / 2.0f;
            this.d.set((getWidth() / 2.0f) - max, height - f, (getWidth() / 2.0f) + max, height + f);
            invalidate();
        }
    }

    public final void c() {
        String r;
        String p;
        kt0 kt0Var = this.w;
        k2d b2 = kt0Var.getMessagesController().b2(Long.valueOf(kt0Var.a));
        int themedColor = kt0Var.getThemedColor(yle.A6);
        TextPaint textPaint = this.b;
        textPaint.setColor(themedColor);
        int themedColor2 = kt0Var.getThemedColor(yle.s6);
        TextPaint textPaint2 = this.c;
        textPaint2.setColor(themedColor2);
        if (b2 == null) {
            r = "";
            p = null;
        } else {
            r = faf.r(b2);
            p = faf.p(b2);
        }
        String M0 = TextUtils.isEmpty(p) ? fj6.M0(2131753111, null) : h50.i("@", p);
        float d = h50.d(156.0f, getWidth(), nm.M(40.0f));
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(r, textPaint, d, truncateAt);
        CharSequence ellipsize2 = TextUtils.ellipsize(M0, textPaint2, d, truncateAt);
        this.n = textPaint.measureText(ellipsize, 0, ellipsize.length());
        this.r = textPaint2.measureText(ellipsize2, 0, ellipsize2.length());
        int ceil = ((int) Math.ceil(this.n)) + 1;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.f = new StaticLayout(ellipsize, textPaint, ceil, alignment, 1.0f, 0.0f, false);
        this.h = new StaticLayout(ellipsize2, textPaint2, ((int) Math.ceil(this.r)) + 1, alignment, 1.0f, 0.0f, false);
        b();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        TextPaint textPaint;
        float f4;
        RectF rectF;
        float f5;
        float f6;
        float f7;
        Canvas canvas2 = canvas;
        if (this.f != null) {
            RectF rectF2 = this.d;
            if (rectF2.isEmpty()) {
                return;
            }
            kt0 kt0Var = this.w;
            qq qqVar = kt0Var.s;
            RectF rectF3 = this.e;
            if (qqVar == null) {
                rectF3.set(rectF2);
                f = 1.0f;
                f2 = 1.0f;
            } else {
                if (!kt0Var.w) {
                    return;
                }
                float f8 = kt0Var.x;
                float interpolation = i63.g.getInterpolation(Math.min(1.0f, 1.15f * f8));
                RectF rectF4 = (RectF) qqVar.a;
                rectF3.set(nm.V1(rectF4.left, rectF2.left, interpolation), nm.V1(rectF4.top, rectF2.top, interpolation), nm.V1(rectF4.right, rectF2.right, interpolation), nm.V1(rectF4.bottom, rectF2.bottom, interpolation));
                f = f8;
                f2 = interpolation;
            }
            int M = nm.M(6.0f);
            float height = rectF3.height() / 2.0f;
            in0 in0Var = this.a;
            in0Var.s(height);
            in0Var.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
            in0Var.draw(canvas2);
            float centerY = rectF3.centerY() - ((this.h.getHeight() + this.f.getHeight()) / 2.0f);
            float centerX = rectF3.centerX() - (this.n / 2.0f);
            float centerX2 = rectF3.centerX() - (this.r / 2.0f);
            canvas2.save();
            canvas2.clipRect(rectF3);
            TextPaint textPaint2 = this.c;
            TextPaint textPaint3 = this.b;
            if (qqVar != null) {
                RectF rectF5 = (RectF) qqVar.c;
                float min = 1.0f - Math.min(1.0f, 1.6f * f);
                float f9 = rectF3.left - ((RectF) qqVar.a).left;
                if (min > 0.0f) {
                    f3 = 2.0f;
                    textPaint = textPaint3;
                    rectF = rectF5;
                    f4 = 0.0f;
                    a(canvas, ((zr1) qqVar.f).e, (RectF) qqVar.b, f9, min, nm.V1(1.0f, 0.6f, 1.0f - min));
                    a(canvas, ((zr1) qqVar.f).getSubtitleTextView(), (RectF) qqVar.d, f9, min, 1.0f);
                } else {
                    textPaint = textPaint3;
                    f4 = 0.0f;
                    f3 = 2.0f;
                    rectF = rectF5;
                }
                bwa titleTextView = ((zr1) qqVar.f).getTitleTextView();
                float textSize = titleTextView.getTextPaint().getTextSize();
                float textSize2 = textSize > f4 ? textPaint.getTextSize() / textSize : 1.0f;
                float textWidth = (titleTextView.getTextWidth() / f3) + rectF.left + titleTextView.getPaddingLeft();
                float centerY2 = rectF.centerY();
                float height2 = (this.f.getHeight() / f3) + centerY;
                float V1 = nm.V1(textWidth, rectF3.centerX(), f2);
                float V12 = nm.V1(centerY2, height2, f2);
                float f10 = 1.0f;
                float min2 = Math.min(1.0f, 2.4f * f);
                if (min2 < 1.0f) {
                    f6 = V12;
                    f7 = f;
                    f5 = textSize2;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, (int) ((1.0f - min2) * 255.0f));
                    float V13 = nm.V1(1.0f, f5, f2);
                    canvas2.translate(V1, f6);
                    canvas2.scale(V13, V13);
                    canvas2.translate(-((titleTextView.getTextWidth() / f3) + titleTextView.getPaddingLeft()), (-rectF.height()) / f3);
                    titleTextView.draw(canvas2);
                    canvas2.restore();
                    f10 = 1.0f;
                } else {
                    f5 = textSize2;
                    f6 = V12;
                    f7 = f;
                    canvas2 = canvas;
                }
                this.s = nm.V1(f10 / f5, f10, f2);
                centerX = V1 - (this.n / f3);
                centerY = f6 - (this.f.getHeight() / f3);
                textPaint.setAlpha((int) (min2 * 255.0f));
                textPaint2.setAlpha((int) (Math.max(0.0f, (f7 - 0.25f) / 0.75f) * 255.0f));
            } else {
                f3 = 2.0f;
                textPaint3.setAlpha(ex7.d4);
                textPaint2.setAlpha(ex7.d4);
            }
            canvas2.save();
            canvas2.translate(centerX, centerY);
            float f11 = this.s;
            canvas2.scale(f11, f11, this.n / f3, this.f.getHeight() / f3);
            this.f.draw(canvas2);
            canvas2.restore();
            this.s = 1.0f;
            canvas2.save();
            canvas2.translate(centerX2, centerY + this.f.getHeight());
            this.h.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            c();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.e.contains(motionEvent.getX(), motionEvent.getY()) || motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }
}
