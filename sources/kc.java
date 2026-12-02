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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kc extends View implements xsb {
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
    public final atb x;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kc(Context context, rr6 rr6Var, String str, int i, atb atbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.n = textPaint2;
        this.x = atbVar;
        setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        setBackground(etb.L0(false));
        setMinimumWidth(gl.M(196.0f));
        setLayoutParams(new LinearLayout.LayoutParams(-1, 48));
        int i2 = etb.E8;
        textPaint.setColor(etb.v0(i2, atbVar));
        textPaint.setTextSize(gl.M(16.0f));
        textPaint2.setColor(etb.v0(i2, atbVar));
        textPaint2.setAlpha(or7.m1);
        textPaint2.setTextSize(gl.M(13.0f));
        String valueOf = String.valueOf(str);
        this.b = valueOf;
        this.c = String.valueOf(i);
        imageReceiver.q0(gl.M(4.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_media_gallery).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, PorterDuff.Mode.MULTIPLY));
        co2 co2Var = new co2(etb.b0(gl.M(6.0f), -13750737), mutate);
        co2Var.x = false;
        int M = gl.M(18.0f);
        int M2 = gl.M(18.0f);
        co2Var.e = M;
        co2Var.f = M2;
        if (rr6Var != null) {
            String str2 = rr6Var.c;
            if (str2 != null) {
                imageReceiver.a0(iq5.g(str2), "30.0_30.0", null, null, co2Var, null, 0);
            } else if (rr6Var.I != null) {
                boolean z = rr6Var.b;
                int i3 = rr6Var.C;
                if (z) {
                    StringBuilder l = nm9.l(i3, "vthumb://", ":");
                    l.append(rr6Var.I);
                    imageReceiver.a0(iq5.g(l.toString()), "30.0_30.0", null, null, co2Var, null, 0);
                } else {
                    StringBuilder l2 = nm9.l(i3, "thumb://", ":");
                    l2.append(rr6Var.I);
                    imageReceiver.a0(iq5.g(l2.toString()), "30.0_30.0", null, null, co2Var, null, 0);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) valueOf);
            sb.append(i <= 0 ? " ".concat(ue6.H(',', "Media", i)) : "");
            setContentDescription(sb.toString());
        }
        imageReceiver.g0(co2Var);
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) valueOf);
        sb2.append(i <= 0 ? " ".concat(ue6.H(',', "Media", i)) : "");
        setContentDescription(sb2.toString());
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingLeft = getPaddingLeft();
        float M = gl.M(30.0f);
        float M2 = gl.M(30.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(paddingLeft, (getMeasuredHeight() - gl.M(30.0f)) / 2.0f, M, M2);
        imageReceiver.h(canvas, null);
        float M3 = paddingLeft + gl.M(30.0f) + gl.M(12.0f);
        if (this.e != null) {
            canvas.save();
            canvas.translate(M3 - this.h, (getMeasuredHeight() - this.e.getHeight()) / 2.0f);
            this.e.draw(canvas);
            M3 = M3 + this.f + gl.M(6.0f);
            canvas.restore();
        }
        if (this.r != null) {
            canvas.save();
            canvas.translate(M3 - this.w, gl.O(1.6f) + ((getMeasuredHeight() - this.r.getHeight()) / 2.0f));
            this.r.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (((View.MeasureSpec.getSize(i) - gl.M(30.0f)) - gl.M(12.0f)) - getPaddingLeft()) - getPaddingRight();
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
            int M = size - ((int) (lineWidth + gl.M(8.0f)));
            TextPaint textPaint2 = this.n;
            StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(this.c, textPaint2, M, truncateAt), textPaint2, Math.max(0, M), alignment, 1.0f, 0.0f, false);
            this.r = staticLayout3;
            this.w = staticLayout3.getLineCount() > 0 ? this.r.getLineLeft(0) : 0.0f;
            this.s = this.r.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension((int) Math.min(gl.M(12.0f) + gl.M(30.0f) + getPaddingLeft() + this.f + gl.M(8.0f) + this.s + getPaddingRight(), View.MeasureSpec.getSize(i)), gl.M(48.0f));
        } else if (View.MeasureSpec.getMode(i) == 1073741824) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(48.0f));
        }
    }

    @Override // xsb
    public final void updateColors() {
        TextPaint textPaint = this.n;
        try {
            int v0 = etb.v0(etb.E8, this.x);
            this.d.setColor(v0);
            textPaint.setColor(v0);
            textPaint.setAlpha(or7.m1);
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
