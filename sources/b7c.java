// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b7c extends FrameLayout implements tqb {
    public final wqb a;
    public boolean b;
    public final y6c c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final z6c f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final mn s;

    public b7c(Context context, wqb wqbVar) {
        super(context);
        this.r = -1;
        this.s = new mn(this, 0L, 320L, r53.h);
        this.a = wqbVar;
        setClipToPadding(false);
        setPadding(hm.L(20.0f), 0, hm.L(20.0f), hm.L(16.0f));
        y6c y6cVar = new y6c(this, context);
        this.c = y6cVar;
        op7.i(y6cVar);
        y6cVar.setTextSize(1, 16.0f);
        y6cVar.setMaxLines(1);
        y6cVar.setSingleLine();
        y6cVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(y6cVar, dve.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        te4.u(14.0f, 2131751394, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float f = (rect.top / 2.0f) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f);
        int round = Math.round(Math.abs(f) * 2.0f);
        textView.setPadding(hm.L(8.0f), f < 0.0f ? round : 0, hm.L(8.0f), f <= 0.0f ? 0 : round);
        s1f.a(textView);
        Paint.FontMetrics fontMetrics2 = y6cVar.getPaint().getFontMetrics();
        y6cVar.getPaint().getTextBounds("x", 0, 1, rect);
        addView(textView, dve.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-(y6cVar.getIncludeFontPadding() ? fontMetrics2.top : fontMetrics2.ascent))) - hm.L(9.0f)) / hm.p), 0.0f, 0.0f));
        z6c z6cVar = new z6c(context);
        this.f = z6cVar;
        op7.i(z6cVar);
        z6cVar.setTextSize(1, 16.0f);
        z6cVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = dve.c(-2.0f, -1);
        this.e = c;
        addView(z6cVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg_copy);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(nd6.M0(2131751700, null));
        s1f.a(imageView);
        addView(imageView, dve.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.lg));
        hashSet.add(Integer.valueOf(brb.mg));
        hashSet.add(Integer.valueOf(brb.Fi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), this.s.e(false, this.r));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.b) {
            View view = this.h ? this.c : this.f;
            Paint U0 = brb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = brb.j0;
            }
            Paint paint = U0;
            if (nd6.a0) {
                canvas.drawRect(0.0f, getMeasuredHeight() - 1, view.getRight(), getMeasuredHeight(), paint);
            } else {
                canvas.drawRect(view.getLeft(), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), paint);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.r = getMeasuredHeight();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.bottomMargin = 0;
        super.onMeasure(makeMeasureSpec, i2);
        if (this.n.getVisibility() == 0) {
            Layout layout = this.f.getLayout();
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - hm.L(42.0f)) {
                layoutParams.bottomMargin = hm.L(26.0f);
                super.onMeasure(makeMeasureSpec, i2);
            }
        }
        if (getMeasuredHeight() > this.r && !this.h) {
            this.r = getMeasuredHeight();
            invalidate();
        } else {
            int measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            this.s.e(true, measuredHeight);
        }
    }

    public void setHandlesColor(int i) {
        z6c z6cVar = this.f;
        if (Build.VERSION.SDK_INT < 29 || q6f.b()) {
            return;
        }
        try {
            Drawable textSelectHandleLeft = z6cVar.getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(i, mode);
            z6cVar.setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandle = z6cVar.getTextSelectHandle();
            textSelectHandle.setColorFilter(i, mode);
            z6cVar.setTextSelectHandle(textSelectHandle);
            Drawable textSelectHandleRight = z6cVar.getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(i, mode);
            z6cVar.setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    @Override // tqb
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.c.setTextColor(brb.v0(i, wqbVar));
        int i2 = brb.L6;
        int v0 = brb.v0(i2, wqbVar);
        TextView textView = this.d;
        textView.setTextColor(v0);
        textView.setBackground(brb.b0(hm.L(9.0f), brb.p1(0.1f, brb.v0(i2, wqbVar))));
        int v02 = brb.v0(i, wqbVar);
        z6c z6cVar = this.f;
        z6cVar.setTextColor(v02);
        z6cVar.setLinkTextColor(brb.v0(i2, wqbVar));
        z6cVar.setHighlightColor(brb.v0(brb.lg, wqbVar));
        setHandlesColor(brb.v0(brb.mg, wqbVar));
        int i3 = brb.Fi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(brb.v0(i3, wqbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(brb.f0(brb.p1(0.1f, brb.v0(i3, wqbVar)), 1, -1));
    }
}
