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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class os0 extends View {
    public final hm0 a;
    public final TextPaint b;
    public final TextPaint c;
    public final RectF d;
    public final RectF e;
    public StaticLayout f;
    public StaticLayout h;
    public float n;
    public float r;
    public float s;
    public final /* synthetic */ ps0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os0(ps0 ps0Var, Context context, dh0 dh0Var) {
        super(context);
        this.w = ps0Var;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.c = textPaint2;
        this.d = new RectF();
        this.e = new RectF();
        this.s = 1.0f;
        hm0 c = dh0Var.c.c(this, null, false);
        this.a = c;
        c.s(pl.M(23.0f));
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(16.0f));
        textPaint2.setTextSize(pl.M(13.0f));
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
        nsa nsaVar;
        nsa nsaVar2;
        nsa nsaVar3;
        ps0 ps0Var = this.w;
        nsaVar = ((e) ps0Var).simpleActionBar;
        View backButton = nsaVar.getBackButton();
        if (backButton == null || this.f == null) {
            return;
        }
        nsaVar2 = ((e) ps0Var).simpleActionBar;
        if (nsaVar2.getHeight() != 0) {
            nsaVar3 = ((e) ps0Var).simpleActionBar;
            float height = (backButton.getHeight() / 2.0f) + backButton.getY() + nsaVar3.getTop();
            float height2 = backButton.getHeight();
            float max = (Math.max(this.n, this.r) + pl.M(36.0f)) / 2.0f;
            float f = height2 / 2.0f;
            this.d.set((getWidth() / 2.0f) - max, height - f, (getWidth() / 2.0f) + max, height + f);
            invalidate();
        }
    }

    public final void c() {
        String r;
        String p;
        ps0 ps0Var = this.w;
        TLRPC.User X1 = ps0Var.getMessagesController().X1(Long.valueOf(ps0Var.a));
        int themedColor = ps0Var.getThemedColor(lvb.G6);
        TextPaint textPaint = this.b;
        textPaint.setColor(themedColor);
        int themedColor2 = ps0Var.getThemedColor(lvb.y6);
        TextPaint textPaint2 = this.c;
        textPaint2.setColor(themedColor2);
        if (X1 == null) {
            r = "";
            p = null;
        } else {
            r = bjc.r(X1);
            p = bjc.p(X1);
        }
        String M0 = TextUtils.isEmpty(p) ? ag6.M0(2131753141, null) : a10.i("@", p);
        float d = a10.d(156.0f, getWidth(), pl.M(40.0f));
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
            ps0 ps0Var = this.w;
            rp rpVar = ps0Var.s;
            RectF rectF3 = this.e;
            if (rpVar == null) {
                rectF3.set(rectF2);
                f = 1.0f;
                f2 = 1.0f;
            } else {
                if (!ps0Var.w) {
                    return;
                }
                float f8 = ps0Var.x;
                float interpolation = j63.g.getInterpolation(Math.min(1.0f, 1.15f * f8));
                RectF rectF4 = (RectF) rpVar.a;
                rectF3.set(pl.T1(rectF4.left, rectF2.left, interpolation), pl.T1(rectF4.top, rectF2.top, interpolation), pl.T1(rectF4.right, rectF2.right, interpolation), pl.T1(rectF4.bottom, rectF2.bottom, interpolation));
                f = f8;
                f2 = interpolation;
            }
            int M = pl.M(6.0f);
            float height = rectF3.height() / 2.0f;
            hm0 hm0Var = this.a;
            hm0Var.s(height);
            hm0Var.setBounds(((int) rectF3.left) - M, ((int) rectF3.top) - M, ((int) rectF3.right) + M, ((int) rectF3.bottom) + M);
            hm0Var.draw(canvas2);
            float centerY = rectF3.centerY() - ((this.h.getHeight() + this.f.getHeight()) / 2.0f);
            float centerX = rectF3.centerX() - (this.n / 2.0f);
            float centerX2 = rectF3.centerX() - (this.r / 2.0f);
            canvas2.save();
            canvas2.clipRect(rectF3);
            TextPaint textPaint2 = this.c;
            TextPaint textPaint3 = this.b;
            if (rpVar != null) {
                RectF rectF5 = (RectF) rpVar.c;
                float min = 1.0f - Math.min(1.0f, 1.6f * f);
                float f9 = rectF3.left - ((RectF) rpVar.a).left;
                if (min > 0.0f) {
                    f3 = 2.0f;
                    textPaint = textPaint3;
                    rectF = rectF5;
                    f4 = 0.0f;
                    a(canvas, ((rr1) rpVar.f).e, (RectF) rpVar.b, f9, min, pl.T1(1.0f, 0.6f, 1.0f - min));
                    a(canvas, ((rr1) rpVar.f).getSubtitleTextView(), (RectF) rpVar.d, f9, min, 1.0f);
                } else {
                    textPaint = textPaint3;
                    f4 = 0.0f;
                    f3 = 2.0f;
                    rectF = rectF5;
                }
                gta titleTextView = ((rr1) rpVar.f).getTitleTextView();
                float textSize = titleTextView.getTextPaint().getTextSize();
                float textSize2 = textSize > f4 ? textPaint.getTextSize() / textSize : 1.0f;
                float textWidth = (titleTextView.getTextWidth() / f3) + rectF.left + titleTextView.getPaddingLeft();
                float centerY2 = rectF.centerY();
                float height2 = (this.f.getHeight() / f3) + centerY;
                float T1 = pl.T1(textWidth, rectF3.centerX(), f2);
                float T12 = pl.T1(centerY2, height2, f2);
                float f10 = 1.0f;
                float min2 = Math.min(1.0f, 2.4f * f);
                if (min2 < 1.0f) {
                    f6 = T12;
                    f7 = f;
                    f5 = textSize2;
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, (int) ((1.0f - min2) * 255.0f));
                    float T13 = pl.T1(1.0f, f5, f2);
                    canvas2.translate(T1, f6);
                    canvas2.scale(T13, T13);
                    canvas2.translate(-((titleTextView.getTextWidth() / f3) + titleTextView.getPaddingLeft()), (-rectF.height()) / f3);
                    titleTextView.draw(canvas2);
                    canvas2.restore();
                    f10 = 1.0f;
                } else {
                    f5 = textSize2;
                    f6 = T12;
                    f7 = f;
                    canvas2 = canvas;
                }
                this.s = pl.T1(f10 / f5, f10, f2);
                centerX = T1 - (this.n / f3);
                centerY = f6 - (this.f.getHeight() / f3);
                textPaint.setAlpha((int) (min2 * 255.0f));
                textPaint2.setAlpha((int) (Math.max(0.0f, (f7 - 0.25f) / 0.75f) * 255.0f));
            } else {
                f3 = 2.0f;
                textPaint3.setAlpha(rt7.d4);
                textPaint2.setAlpha(rt7.d4);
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
