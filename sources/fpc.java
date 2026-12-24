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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fpc extends FrameLayout implements e8c {
    public final h8c a;
    public boolean b;
    public final cpc c;
    public final TextView d;
    public final FrameLayout.LayoutParams e;
    public final dpc f;
    public boolean h;
    public final ImageView n;
    public int r;
    public final io s;

    public fpc(Context context, h8c h8cVar) {
        super(context);
        this.r = -1;
        this.s = new io(this, 0L, 320L, m93.h);
        this.a = h8cVar;
        setClipToPadding(false);
        setPadding(cn.M(20.0f), 0, cn.M(20.0f), cn.M(16.0f));
        cpc cpcVar = new cpc(this, context);
        this.c = cpcVar;
        j38.i(cpcVar);
        cpcVar.setTextSize(1, 16.0f);
        cpcVar.setMaxLines(1);
        cpcVar.setSingleLine();
        cpcVar.setEllipsize(TextUtils.TruncateAt.END);
        addView(cpcVar, mgf.c(-2.0f, -1));
        TextView textView = new TextView(context);
        this.d = textView;
        rl4.u(14.0f, 2131751384, 1, textView, null);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        Rect rect = new Rect();
        Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
        textView.getPaint().getTextBounds("x", 0, 1, rect);
        float B = ax2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rect.top / 2.0f);
        int round = Math.round(Math.abs(B) * 2.0f);
        textView.setPadding(cn.M(8.0f), B < 0.0f ? round : 0, cn.M(8.0f), B <= 0.0f ? 0 : round);
        anf.a(textView);
        Paint.FontMetrics fontMetrics2 = cpcVar.getPaint().getFontMetrics();
        cpcVar.getPaint().getTextBounds("x", 0, 1, rect);
        addView(textView, mgf.d(-2, 18.0f, 53, 0.0f, Math.max(0.0f, (((rect.top / 2.0f) + (-(cpcVar.getIncludeFontPadding() ? fontMetrics2.top : fontMetrics2.ascent))) - cn.M(9.0f)) / cn.p), 0.0f, 0.0f));
        dpc dpcVar = new dpc(context);
        this.f = dpcVar;
        j38.i(dpcVar);
        dpcVar.setTextSize(1, 16.0f);
        dpcVar.setTextIsSelectable(true);
        FrameLayout.LayoutParams c = mgf.c(-2.0f, -1);
        this.e = c;
        addView(dpcVar, c);
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg_copy);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(xo6.M0(2131751690, null));
        anf.a(imageView);
        addView(imageView, mgf.d(38, 38.0f, 85, 0.0f, 0.0f, -16.0f, -12.0f));
        imageView.setVisibility(8);
        updateColors();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.fg));
        hashSet.add(Integer.valueOf(l8c.gg));
        hashSet.add(Integer.valueOf(l8c.xi));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), this.s.f(false, this.r));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.b) {
            View view = this.h ? this.c : this.f;
            Paint V0 = l8c.V0(this.a);
            if (V0 == null) {
                V0 = l8c.h0;
            }
            Paint paint = V0;
            if (xo6.a0) {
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
            if (layout.getLineCount() > 0 && layout.getLineRight(layout.getLineCount() - 1) > layout.getWidth() - cn.M(42.0f)) {
                layoutParams.bottomMargin = cn.M(26.0f);
                super.onMeasure(makeMeasureSpec, i2);
            }
        }
        if (getMeasuredHeight() > this.r && !this.h) {
            this.r = getMeasuredHeight();
            invalidate();
        } else {
            int measuredHeight = getMeasuredHeight();
            this.r = measuredHeight;
            this.s.f(true, measuredHeight);
        }
    }

    public void setHandlesColor(int i) {
        dpc dpcVar = this.f;
        if (Build.VERSION.SDK_INT < 29 || esf.b()) {
            return;
        }
        try {
            Drawable textSelectHandleLeft = dpcVar.getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(i, mode);
            dpcVar.setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandle = dpcVar.getTextSelectHandle();
            textSelectHandle.setColorFilter(i, mode);
            dpcVar.setTextSelectHandle(textSelectHandle);
            Drawable textSelectHandleRight = dpcVar.getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(i, mode);
            dpcVar.setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    @Override // e8c
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.c.setTextColor(l8c.u0(i, h8cVar));
        int i2 = l8c.F6;
        int u0 = l8c.u0(i2, h8cVar);
        TextView textView = this.d;
        textView.setTextColor(u0);
        textView.setBackground(l8c.Z(cn.M(9.0f), l8c.q1(0.1f, l8c.u0(i2, h8cVar))));
        int u02 = l8c.u0(i, h8cVar);
        dpc dpcVar = this.f;
        dpcVar.setTextColor(u02);
        dpcVar.setLinkTextColor(l8c.u0(i2, h8cVar));
        dpcVar.setHighlightColor(l8c.u0(l8c.fg, h8cVar));
        setHandlesColor(l8c.u0(l8c.gg, h8cVar));
        int i3 = l8c.xi;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(l8c.u0(i3, h8cVar), PorterDuff.Mode.SRC_IN);
        ImageView imageView = this.n;
        imageView.setColorFilter(porterDuffColorFilter);
        imageView.setBackground(l8c.d0(l8c.q1(0.1f, l8c.u0(i3, h8cVar)), 1, -1));
    }
}
