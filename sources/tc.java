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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tc extends View implements evb {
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
    public final hvb x;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tc(Context context, ws6 ws6Var, String str, int i, hvb hvbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.n = textPaint2;
        this.x = hvbVar;
        setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        setBackground(lvb.L0(false));
        setMinimumWidth(pl.M(196.0f));
        setLayoutParams(new LinearLayout.LayoutParams(-1, 48));
        int i2 = lvb.E8;
        textPaint.setColor(lvb.v0(i2, hvbVar));
        textPaint.setTextSize(pl.M(16.0f));
        textPaint2.setColor(lvb.v0(i2, hvbVar));
        textPaint2.setAlpha(rt7.m1);
        textPaint2.setTextSize(pl.M(13.0f));
        String valueOf = String.valueOf(str);
        this.b = valueOf;
        this.c = String.valueOf(i);
        imageReceiver.q0(pl.M(4.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_media_gallery).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(1308622847, PorterDuff.Mode.MULTIPLY));
        qo2 qo2Var = new qo2(lvb.b0(pl.M(6.0f), -13750737), mutate);
        qo2Var.x = false;
        int M = pl.M(18.0f);
        int M2 = pl.M(18.0f);
        qo2Var.e = M;
        qo2Var.f = M2;
        if (ws6Var != null) {
            String str2 = ws6Var.c;
            if (str2 != null) {
                imageReceiver.a0(lr5.g(str2), "30.0_30.0", null, null, qo2Var, null, 0);
            } else if (ws6Var.I != null) {
                boolean z = ws6Var.b;
                int i3 = ws6Var.C;
                if (z) {
                    StringBuilder l = io9.l(i3, "vthumb://", ":");
                    l.append(ws6Var.I);
                    imageReceiver.a0(lr5.g(l.toString()), "30.0_30.0", null, null, qo2Var, null, 0);
                } else {
                    StringBuilder l2 = io9.l(i3, "thumb://", ":");
                    l2.append(ws6Var.I);
                    imageReceiver.a0(lr5.g(l2.toString()), "30.0_30.0", null, null, qo2Var, null, 0);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) valueOf);
            sb.append(i <= 0 ? " ".concat(ag6.H(',', "Media", i)) : "");
            setContentDescription(sb.toString());
        }
        imageReceiver.g0(qo2Var);
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) valueOf);
        sb2.append(i <= 0 ? " ".concat(ag6.H(',', "Media", i)) : "");
        setContentDescription(sb2.toString());
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingLeft = getPaddingLeft();
        float M = pl.M(30.0f);
        float M2 = pl.M(30.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(paddingLeft, (getMeasuredHeight() - pl.M(30.0f)) / 2.0f, M, M2);
        imageReceiver.h(canvas, null);
        float M3 = paddingLeft + pl.M(30.0f) + pl.M(12.0f);
        if (this.e != null) {
            canvas.save();
            canvas.translate(M3 - this.h, (getMeasuredHeight() - this.e.getHeight()) / 2.0f);
            this.e.draw(canvas);
            M3 = M3 + this.f + pl.M(6.0f);
            canvas.restore();
        }
        if (this.r != null) {
            canvas.save();
            canvas.translate(M3 - this.w, pl.O(1.6f) + ((getMeasuredHeight() - this.r.getHeight()) / 2.0f));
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
        int size = (((View.MeasureSpec.getSize(i) - pl.M(30.0f)) - pl.M(12.0f)) - getPaddingLeft()) - getPaddingRight();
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
            int M = size - ((int) (lineWidth + pl.M(8.0f)));
            TextPaint textPaint2 = this.n;
            StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(this.c, textPaint2, M, truncateAt), textPaint2, Math.max(0, M), alignment, 1.0f, 0.0f, false);
            this.r = staticLayout3;
            this.w = staticLayout3.getLineCount() > 0 ? this.r.getLineLeft(0) : 0.0f;
            this.s = this.r.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension((int) Math.min(pl.M(12.0f) + pl.M(30.0f) + getPaddingLeft() + this.f + pl.M(8.0f) + this.s + getPaddingRight(), View.MeasureSpec.getSize(i)), pl.M(48.0f));
        } else if (View.MeasureSpec.getMode(i) == 1073741824) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(48.0f));
        }
    }

    @Override // evb
    public final void updateColors() {
        TextPaint textPaint = this.n;
        try {
            int v0 = lvb.v0(lvb.E8, this.x);
            this.d.setColor(v0);
            textPaint.setColor(v0);
            textPaint.setAlpha(rt7.m1);
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
