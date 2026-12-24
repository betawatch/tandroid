// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cq4 extends FrameLayout implements e8c {
    public ValueAnimator H;
    public boolean I;
    public final io J;
    public final Paint K;
    public final /* synthetic */ FiltersSetupActivity L;
    public final p5b a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final bq4 n;
    public boolean r;
    public final do6 s;
    public boolean w;
    public float x;
    public vp7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        h8c h8cVar;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new io(this, 0L, 420L, m93.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = l8c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i, null, mode);
        imageView.setContentDescription(xo6.M0(2131750628, null));
        imageView.setClickable(true);
        addView(imageView, mgf.d(48, 48.0f, (xo6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, mgf.d(20, 20.0f, (xo6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        p5bVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        n9c.W(p5bVar, l8c.A6, null);
        p5bVar.setTextSize(16);
        p5bVar.setMaxLines(1);
        p5bVar.setGravity((xo6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        n9c.x(this, drawable, i, null, mode);
        p5bVar.i(drawable);
        int i2 = l8c.xi;
        h8cVar = ((e) filtersSetupActivity).resourceProvider;
        p5bVar.setEmojiColor(l8c.u0(i2, h8cVar));
        boolean z = xo6.a0;
        addView(p5bVar, mgf.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        n9c.X(textView, l8c.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(xo6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = xo6.a0;
        addView(textView, mgf.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        do6 do6Var = new do6();
        this.s = do6Var;
        do6Var.D = true;
        do6Var.t = 2.0f;
        int i3 = l8c.c6;
        int v0 = l8c.v0(null, i3, false);
        do6Var.h(l8c.q1(0.4f, v0), l8c.q1(1.0f, v0), l8c.q1(0.9f, v0), l8c.q1(1.7f, v0));
        int M = cn.M(1.0f);
        do6Var.x.setStrokeWidth(M);
        do6Var.k(40.0f);
        bq4 bq4Var = new bq4(this, context, M, (byte) 0);
        this.n = bq4Var;
        do6Var.setCallback(bq4Var);
        bq4Var.setFocusable(false);
        bq4Var.setScaleType(scaleType);
        l4a d0 = l8c.d0(v0, 1, -1);
        j9c M2 = n9c.M(i3);
        bq4Var.setBackground(d0);
        n9c.j(bq4Var, d0, null, M2, null);
        n9c.s(bq4Var, i, null, mode);
        bq4Var.setContentDescription(xo6.M0(2131750627, null));
        bq4Var.setVisibility(8);
        bq4Var.setImageResource(R.drawable.msg_link_folder);
        n9c.s(bq4Var, i, null, mode);
        boolean z3 = xo6.a0;
        addView(bq4Var, mgf.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        bq4Var.setOnClickListener(new xk3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        l4a d02 = l8c.d0(l8c.v0(null, i3, false), 1, -1);
        j9c M3 = n9c.M(i3);
        imageView2.setBackground(d02);
        n9c.j(imageView2, d02, null, M3, null);
        n9c.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(xo6.M0(2131754834, null));
        addView(imageView2, mgf.d(40, 40.0f, (xo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public vp7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.J.e(this.I);
        if (e > 0.0f) {
            int v0 = l8c.v0(null, l8c.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(cn.M(12.0f) * e, 0.0f, cn.M(3.0f), l8c.q1(e, 301989888));
            float M = cn.M(8.0f) * e;
            float M2 = cn.M(12.0f) * e;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = l8c.h0.getAlpha();
            l8c.h0.setAlpha((int) ((1.0f - e) * alpha));
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(62.0f) : 0), getMeasuredHeight() - 1, l8c.h0);
            l8c.h0.setAlpha(alpha);
        }
        vp7 vp7Var = this.y;
        if (vp7Var != null) {
            boolean z = vp7Var.p;
            float f = this.x;
            if (z) {
                if (f != 1.0f) {
                    this.x = f + 0.10666667f;
                    invalidate();
                }
            } else if (f != 0.0f) {
                this.x = f - 0.10666667f;
                invalidate();
            }
        }
        float i = Utilities.i(this.x, 1.0f, 0.0f);
        this.x = i;
        p5b p5bVar = this.a;
        p5bVar.setRightDrawableScale(i);
        p5bVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
    }

    public void setDragging(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        invalidate();
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        this.h.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.c.setOnTouchListener(onTouchListener);
    }

    @Override // e8c
    public final void updateColors() {
        h8c h8cVar;
        try {
            p5b p5bVar = this.a;
            if (p5bVar != null) {
                int i = l8c.xi;
                h8cVar = ((e) this.L).resourceProvider;
                p5bVar.setEmojiColor(l8c.u0(i, h8cVar));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
