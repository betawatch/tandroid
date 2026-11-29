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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ld extends View implements tqb {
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
    public final wqb x;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ld(Context context, lq6 lq6Var, String str, int i, wqb wqbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.n = textPaint2;
        this.x = wqbVar;
        setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        setBackground(brb.L0(false));
        setMinimumWidth(hm.L(196.0f));
        setLayoutParams(new LinearLayout.LayoutParams(-1, 48));
        int i2 = brb.E8;
        textPaint.setColor(brb.v0(i2, wqbVar));
        textPaint.setTextSize(hm.L(16.0f));
        textPaint2.setColor(brb.v0(i2, wqbVar));
        textPaint2.setAlpha(op7.m1);
        textPaint2.setTextSize(hm.L(13.0f));
        String valueOf = String.valueOf(str);
        this.b = valueOf;
        this.c = String.valueOf(i);
        imageReceiver.q0(hm.L(4.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_media_gallery).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, PorterDuff.Mode.MULTIPLY));
        go2 go2Var = new go2(brb.b0(hm.L(6.0f), -13750737), mutate);
        go2Var.x = false;
        int L = hm.L(18.0f);
        int L2 = hm.L(18.0f);
        go2Var.e = L;
        go2Var.f = L2;
        if (lq6Var != null) {
            String str2 = lq6Var.c;
            if (str2 != null) {
                imageReceiver.a0(ep5.g(str2), "30.0_30.0", null, null, go2Var, null, 0);
            } else if (lq6Var.I != null) {
                boolean z = lq6Var.b;
                int i3 = lq6Var.C;
                if (z) {
                    StringBuilder m = mk9.m(i3, "vthumb://", ":");
                    m.append(lq6Var.I);
                    imageReceiver.a0(ep5.g(m.toString()), "30.0_30.0", null, null, go2Var, null, 0);
                } else {
                    StringBuilder m2 = mk9.m(i3, "thumb://", ":");
                    m2.append(lq6Var.I);
                    imageReceiver.a0(ep5.g(m2.toString()), "30.0_30.0", null, null, go2Var, null, 0);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) valueOf);
            sb.append(i <= 0 ? " ".concat(nd6.H(',', "Media", i)) : "");
            setContentDescription(sb.toString());
        }
        imageReceiver.g0(go2Var);
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) valueOf);
        sb2.append(i <= 0 ? " ".concat(nd6.H(',', "Media", i)) : "");
        setContentDescription(sb2.toString());
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingLeft = getPaddingLeft();
        float L = hm.L(30.0f);
        float L2 = hm.L(30.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(paddingLeft, (getMeasuredHeight() - hm.L(30.0f)) / 2.0f, L, L2);
        imageReceiver.h(canvas, null);
        float L3 = paddingLeft + hm.L(30.0f) + hm.L(12.0f);
        if (this.e != null) {
            canvas.save();
            canvas.translate(L3 - this.h, (getMeasuredHeight() - this.e.getHeight()) / 2.0f);
            this.e.draw(canvas);
            L3 = L3 + this.f + hm.L(6.0f);
            canvas.restore();
        }
        if (this.r != null) {
            canvas.save();
            canvas.translate(L3 - this.w, hm.N(1.6f) + ((getMeasuredHeight() - this.r.getHeight()) / 2.0f));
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
        int size = (((View.MeasureSpec.getSize(i) - hm.L(30.0f)) - hm.L(12.0f)) - getPaddingLeft()) - getPaddingRight();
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
            int L = size - ((int) (lineWidth + hm.L(8.0f)));
            TextPaint textPaint2 = this.n;
            StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(this.c, textPaint2, L, truncateAt), textPaint2, Math.max(0, L), alignment, 1.0f, 0.0f, false);
            this.r = staticLayout3;
            this.w = staticLayout3.getLineCount() > 0 ? this.r.getLineLeft(0) : 0.0f;
            this.s = this.r.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension((int) Math.min(hm.L(12.0f) + hm.L(30.0f) + getPaddingLeft() + this.f + hm.L(8.0f) + this.s + getPaddingRight(), View.MeasureSpec.getSize(i)), hm.L(48.0f));
        } else if (View.MeasureSpec.getMode(i) == 1073741824) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(48.0f));
        }
    }

    @Override // tqb
    public final void updateColors() {
        TextPaint textPaint = this.n;
        try {
            int v0 = brb.v0(brb.E8, this.x);
            this.d.setColor(v0);
            textPaint.setColor(v0);
            textPaint.setAlpha(op7.m1);
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
