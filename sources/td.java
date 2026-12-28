// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class td extends View implements tie {
    public final ImageReceiver a;
    public final String b;
    public final String c;
    public final TextPaint d;
    public StaticLayout e;
    public float f;
    public float h;
    public final TextPaint n;
    public StaticLayout r;
    public float s;
    public float w;
    public final wie x;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public td(Context context, uu6 uu6Var, String str, int i, wie wieVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.n = textPaint2;
        this.x = wieVar;
        setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        setBackground(aje.L0(false));
        setMinimumWidth(nm.M(196.0f));
        setLayoutParams(new LinearLayout.LayoutParams(-1, 48));
        int i2 = aje.y8;
        textPaint.setColor(aje.u0(i2, wieVar));
        textPaint.setTextSize(nm.M(16.0f));
        textPaint2.setColor(aje.u0(i2, wieVar));
        textPaint2.setAlpha(yv7.m1);
        textPaint2.setTextSize(nm.M(13.0f));
        String valueOf = String.valueOf(str);
        this.b = valueOf;
        this.c = String.valueOf(i);
        imageReceiver.o0(nm.M(4.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_media_gallery).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, PorterDuff.Mode.MULTIPLY));
        vo2 vo2Var = new vo2(aje.Z(nm.M(6.0f), -13750737), mutate);
        vo2Var.x = false;
        int M = nm.M(18.0f);
        int M2 = nm.M(18.0f);
        vo2Var.e = M;
        vo2Var.f = M2;
        if (uu6Var != null) {
            String str2 = uu6Var.c;
            if (str2 != null) {
                imageReceiver.Y(yt5.g(str2), "30.0_30.0", null, null, vo2Var, null, 0);
            } else if (uu6Var.I != null) {
                boolean z = uu6Var.b;
                int i3 = uu6Var.C;
                if (z) {
                    StringBuilder m = emb.m(i3, "vthumb://", ":");
                    m.append(uu6Var.I);
                    imageReceiver.Y(yt5.g(m.toString()), "30.0_30.0", null, null, vo2Var, null, 0);
                } else {
                    StringBuilder m2 = emb.m(i3, "thumb://", ":");
                    m2.append(uu6Var.I);
                    imageReceiver.Y(yt5.g(m2.toString()), "30.0_30.0", null, null, vo2Var, null, 0);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) valueOf);
            sb.append(i <= 0 ? " ".concat(ki6.H(',', "Media", i)) : "");
            setContentDescription(sb.toString());
        }
        imageReceiver.e0(vo2Var);
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) valueOf);
        sb2.append(i <= 0 ? " ".concat(ki6.H(',', "Media", i)) : "");
        setContentDescription(sb2.toString());
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingLeft = getPaddingLeft();
        float M = nm.M(30.0f);
        float M2 = nm.M(30.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(paddingLeft, (getMeasuredHeight() - nm.M(30.0f)) / 2.0f, M, M2);
        imageReceiver.g(canvas);
        float M3 = paddingLeft + nm.M(30.0f) + nm.M(12.0f);
        if (this.e != null) {
            canvas.save();
            canvas.translate(M3 - this.h, (getMeasuredHeight() - this.e.getHeight()) / 2.0f);
            this.e.draw(canvas);
            M3 = M3 + this.f + nm.M(6.0f);
            canvas.restore();
        }
        if (this.r != null) {
            canvas.save();
            canvas.translate(M3 - this.w, nm.O(1.6f) + ((getMeasuredHeight() - this.r.getHeight()) / 2.0f));
            this.r.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (((View.MeasureSpec.getSize(i) - nm.M(30.0f)) - nm.M(12.0f)) - getPaddingLeft()) - getPaddingRight();
        StaticLayout staticLayout = this.e;
        if (staticLayout == null || staticLayout.getWidth() != size) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            String str = this.b;
            TextPaint textPaint = this.d;
            CharSequence ellipsize = TextUtils.ellipsize(str, textPaint, size, truncateAt);
            int max = Math.max(0, size);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            StaticLayout staticLayout2 = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
            this.e = staticLayout2;
            this.h = staticLayout2.getLineCount() > 0 ? this.e.getLineLeft(0) : 0.0f;
            float lineWidth = this.e.getLineCount() > 0 ? this.e.getLineWidth(0) : 0.0f;
            this.f = lineWidth;
            int M = size - ((int) (lineWidth + nm.M(8.0f)));
            TextPaint textPaint2 = this.n;
            StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(this.c, textPaint2, M, truncateAt), textPaint2, Math.max(0, M), alignment, 1.0f, 0.0f, false);
            this.r = staticLayout3;
            this.w = staticLayout3.getLineCount() > 0 ? this.r.getLineLeft(0) : 0.0f;
            this.s = this.r.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension((int) Math.min(nm.M(12.0f) + nm.M(30.0f) + getPaddingLeft() + this.f + nm.M(8.0f) + this.s + getPaddingRight(), View.MeasureSpec.getSize(i)), nm.M(48.0f));
        } else if (View.MeasureSpec.getMode(i) == 1073741824) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(48.0f));
        }
    }

    @Override // tie
    public final void updateColors() {
        TextPaint textPaint = this.n;
        try {
            int u0 = aje.u0(aje.y8, this.x);
            this.d.setColor(u0);
            textPaint.setColor(u0);
            textPaint.setAlpha(yv7.m1);
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
