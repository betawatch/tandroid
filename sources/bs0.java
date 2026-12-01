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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bs0 extends View {
    public final ul0 a;
    public final TextPaint b;
    public final TextPaint c;
    public final RectF d;
    public final RectF e;
    public StaticLayout f;
    public StaticLayout h;
    public float n;
    public float r;
    public float s;
    public final /* synthetic */ cs0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs0(cs0 cs0Var, Context context, pg0 pg0Var) {
        super(context);
        this.w = cs0Var;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.c = textPaint2;
        this.d = new RectF();
        this.e = new RectF();
        this.s = 1.0f;
        ul0 c = pg0Var.c.c(this, null, false);
        this.a = c;
        c.s(gl.M(23.0f));
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(16.0f));
        textPaint2.setTextSize(gl.M(13.0f));
        setOnClickListener(new k1(this, (byte) 21));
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
        lqa lqaVar;
        lqa lqaVar2;
        lqa lqaVar3;
        cs0 cs0Var = this.w;
        lqaVar = ((e) cs0Var).simpleActionBar;
        View backButton = lqaVar.getBackButton();
        if (backButton == null || this.f == null) {
            return;
        }
        lqaVar2 = ((e) cs0Var).simpleActionBar;
        if (lqaVar2.getHeight() != 0) {
            lqaVar3 = ((e) cs0Var).simpleActionBar;
            float height = (backButton.getHeight() / 2.0f) + backButton.getY() + lqaVar3.getTop();
            float height2 = backButton.getHeight();
            float max = (Math.max(this.n, this.r) + gl.M(36.0f)) / 2.0f;
            float f = height2 / 2.0f;
            this.d.set((getWidth() / 2.0f) - max, height - f, (getWidth() / 2.0f) + max, height + f);
            invalidate();
        }
    }

    public final void c() {
        String r;
        String p;
        cs0 cs0Var = this.w;
        TLRPC.User X1 = cs0Var.getMessagesController().X1(Long.valueOf(cs0Var.a));
        int themedColor = cs0Var.getThemedColor(etb.G6);
        TextPaint textPaint = this.b;
        textPaint.setColor(themedColor);
        int themedColor2 = cs0Var.getThemedColor(etb.y6);
        TextPaint textPaint2 = this.c;
        textPaint2.setColor(themedColor2);
        if (X1 == null) {
            r = "";
            p = null;
        } else {
            r = rgc.r(X1);
            p = rgc.p(X1);
        }
        String M0 = TextUtils.isEmpty(p) ? ue6.M0(2131753141, null) : m00.i("@", p);
        float d = m00.d(156.0f, getWidth(), gl.M(40.0f));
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
            cs0 cs0Var = this.w;
            dp dpVar = cs0Var.s;
            RectF rectF3 = this.e;
            if (dpVar == null) {
                rectF3.set(rectF2);
                f = 1.0f;
                f2 = 1.0f;
            } else {
                if (!cs0Var.w) {
                    return;
                }
                float f8 = cs0Var.x;
                float interpolation = q53.g.getInterpolation(Math.min(1.0f, 1.15f * f8));
                RectF rectF4 = (RectF) dpVar.a;
                rectF3.set(gl.S1(rectF4.left, rectF2.left, interpolation), gl.S1(rectF4.top, rectF2.top, interpolation), gl.S1(rectF4.right, rectF2.right, interpolation), gl.S1(rectF4.bottom, rectF2.bottom, interpolation));
                f = f8;
                f2 = interpolation;
            }
            int M = gl.M(6.0f);
            float height = rectF3.height() / 2.0f;
            ul0 ul0Var = this.a;
            ul0Var.s(height);
            ul0Var.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
            ul0Var.draw(canvas2);
            float centerY = rectF3.centerY() - ((this.h.getHeight() + this.f.getHeight()) / 2.0f);
            float centerX = rectF3.centerX() - (this.n / 2.0f);
            float centerX2 = rectF3.centerX() - (this.r / 2.0f);
            canvas2.save();
            canvas2.clipRect(rectF3);
            TextPaint textPaint2 = this.c;
            TextPaint textPaint3 = this.b;
            if (dpVar != null) {
                RectF rectF5 = (RectF) dpVar.c;
                float min = 1.0f - Math.min(1.0f, 1.6f * f);
                float f9 = rectF3.left - ((RectF) dpVar.a).left;
                if (min > 0.0f) {
                    f3 = 2.0f;
                    textPaint = textPaint3;
                    rectF = rectF5;
                    f4 = 0.0f;
                    a(canvas, ((er1) dpVar.f).e, (RectF) dpVar.b, f9, min, gl.S1(1.0f, 0.6f, 1.0f - min));
                    a(canvas, ((er1) dpVar.f).getSubtitleTextView(), (RectF) dpVar.d, f9, min, 1.0f);
                } else {
                    textPaint = textPaint3;
                    f4 = 0.0f;
                    f3 = 2.0f;
                    rectF = rectF5;
                }
                era titleTextView = ((er1) dpVar.f).getTitleTextView();
                float textSize = titleTextView.getTextPaint().getTextSize();
                float textSize2 = textSize > f4 ? textPaint.getTextSize() / textSize : 1.0f;
                float textWidth = (titleTextView.getTextWidth() / f3) + rectF.left + titleTextView.getPaddingLeft();
                float centerY2 = rectF.centerY();
                float height2 = (this.f.getHeight() / f3) + centerY;
                float S1 = gl.S1(textWidth, rectF3.centerX(), f2);
                float S12 = gl.S1(centerY2, height2, f2);
                float f10 = 1.0f;
                float min2 = Math.min(1.0f, 2.4f * f);
                if (min2 < 1.0f) {
                    f6 = S12;
                    f7 = f;
                    f5 = textSize2;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, (int) ((1.0f - min2) * 255.0f));
                    float S13 = gl.S1(1.0f, f5, f2);
                    canvas2.translate(S1, f6);
                    canvas2.scale(S13, S13);
                    canvas2.translate(-((titleTextView.getTextWidth() / f3) + titleTextView.getPaddingLeft()), (-rectF.height()) / f3);
                    titleTextView.draw(canvas2);
                    canvas2.restore();
                    f10 = 1.0f;
                } else {
                    f5 = textSize2;
                    f6 = S12;
                    f7 = f;
                    canvas2 = canvas;
                }
                this.s = gl.S1(f10 / f5, f10, f2);
                centerX = S1 - (this.n / f3);
                centerY = f6 - (this.f.getHeight() / f3);
                textPaint.setAlpha((int) (min2 * 255.0f));
                textPaint2.setAlpha((int) (Math.max(0.0f, (f7 - 0.25f) / 0.75f) * 255.0f));
            } else {
                f3 = 2.0f;
                textPaint3.setAlpha(or7.d4);
                textPaint2.setAlpha(or7.d4);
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
