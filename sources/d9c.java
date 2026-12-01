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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d9c extends FrameLayout implements vsb {
    public final ysb a;
    public boolean b;
    public final a9c c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final b9c f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final lm s;

    public d9c(Context context, ysb ysbVar) {
        super(context);
        this.r = -1;
        this.s = new lm(this, 0L, 320L, q53.h);
        this.a = ysbVar;
        setClipToPadding(false);
        setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(16.0f));
        a9c a9cVar = new a9c(this, context);
        this.c = a9cVar;
        nr7.i(a9cVar);
        a9cVar.setTextSize(1, 16.0f);
        a9cVar.setMaxLines(1);
        a9cVar.setSingleLine();
        a9cVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(a9cVar, uxe.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        of4.v(14.0f, 2131751418, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = et2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        textView.setPadding(gl.M(8.0f), B < 0.0f ? round : 0, gl.M(8.0f), B <= 0.0f ? 0 : round);
        f4f.a(textView);
        Paint.FontMetrics fontMetrics2 = a9cVar.getPaint().getFontMetrics();
        a9cVar.getPaint().getTextBounds("x", 0, 1, rect);
        addView(textView, uxe.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-(a9cVar.getIncludeFontPadding() ? fontMetrics2.top : fontMetrics2.ascent))) - gl.M(9.0f)) / gl.p), 0.0f, 0.0f));
        b9c b9cVar = new b9c(context);
        this.f = b9cVar;
        nr7.i(b9cVar);
        b9cVar.setTextSize(1, 16.0f);
        b9cVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = uxe.c(-2.0f, -1);
        this.e = c;
        addView(b9cVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg_copy);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ve6.M0(2131751724, null));
        f4f.a(imageView);
        addView(imageView, uxe.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.lg));
        hashSet.add(Integer.valueOf(ctb.mg));
        hashSet.add(Integer.valueOf(ctb.Fi));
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
            Paint U0 = ctb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = ctb.j0;
            }
            Paint paint = U0;
            if (ve6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - gl.M(42.0f)) {
                layoutParams.bottomMargin = gl.M(26.0f);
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
        b9c b9cVar = this.f;
        if (Build.VERSION.SDK_INT < 29 || c9f.b()) {
            return;
        }
        try {
            Drawable textSelectHandleLeft = b9cVar.getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(i, mode);
            b9cVar.setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandle = b9cVar.getTextSelectHandle();
            textSelectHandle.setColorFilter(i, mode);
            b9cVar.setTextSelectHandle(textSelectHandle);
            Drawable textSelectHandleRight = b9cVar.getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(i, mode);
            b9cVar.setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    @Override // vsb
    public final void updateColors() {
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.c.setTextColor(ctb.v0(i, ysbVar));
        int i2 = ctb.L6;
        int v0 = ctb.v0(i2, ysbVar);
        TextView textView = this.d;
        textView.setTextColor(v0);
        textView.setBackground(ctb.b0(gl.M(9.0f), ctb.p1(0.1f, ctb.v0(i2, ysbVar))));
        int v02 = ctb.v0(i, ysbVar);
        b9c b9cVar = this.f;
        b9cVar.setTextColor(v02);
        b9cVar.setLinkTextColor(ctb.v0(i2, ysbVar));
        b9cVar.setHighlightColor(ctb.v0(ctb.lg, ysbVar));
        setHandlesColor(ctb.v0(ctb.mg, ysbVar));
        int i3 = ctb.Fi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(ctb.v0(i3, ysbVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(ctb.f0(ctb.p1(0.1f, ctb.v0(i3, ysbVar)), 1, -1));
    }
}
