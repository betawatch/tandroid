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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bl4 extends FrameLayout implements h0c {
    public ValueAnimator E;
    public boolean F;
    public final gn G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final xxa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final al4 n;
    public boolean r;
    public final ci6 s;
    public boolean w;
    public float x;
    public vj7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        k0c k0cVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new gn(this, 0L, 420L, a73.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = p0c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i, null, mode);
        imageView.setContentDescription(wi6.M0(2131750661, null));
        imageView.setClickable(true);
        addView(imageView, n6f.d(48, 48.0f, (wi6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, n6f.d(20, 20.0f, (wi6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        xxaVar.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        r1c.W(xxaVar, p0c.A6, null);
        xxaVar.setTextSize(16);
        xxaVar.setMaxLines(1);
        xxaVar.setGravity((wi6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        r1c.x(this, drawable, i, null, mode);
        xxaVar.i(drawable);
        int i2 = p0c.xi;
        k0cVar = ((e) filtersSetupActivity).resourceProvider;
        xxaVar.setEmojiColor(p0c.u0(i2, k0cVar));
        boolean z = wi6.a0;
        addView(xxaVar, n6f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        r1c.X(textView, p0c.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(wi6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = wi6.a0;
        addView(textView, n6f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        ci6 ci6Var = new ci6();
        this.s = ci6Var;
        ci6Var.D = true;
        ci6Var.t = 2.0f;
        int i3 = p0c.c6;
        int v0 = p0c.v0(null, i3, false);
        ci6Var.h(p0c.p1(0.4f, v0), p0c.p1(1.0f, v0), p0c.p1(0.9f, v0), p0c.p1(1.7f, v0));
        int M = bm.M(1.0f);
        ci6Var.x.setStrokeWidth(M);
        ci6Var.k(40.0f);
        al4 al4Var = new al4(this, context, M, (byte) 0);
        this.n = al4Var;
        ci6Var.setCallback(al4Var);
        al4Var.setFocusable(false);
        al4Var.setScaleType(scaleType);
        tx9 d0 = p0c.d0(v0, 1, -1);
        n1c M2 = r1c.M(i3);
        al4Var.setBackground(d0);
        r1c.j(al4Var, d0, null, M2, null);
        r1c.s(al4Var, i, null, mode);
        al4Var.setContentDescription(wi6.M0(2131750660, null));
        al4Var.setVisibility(8);
        al4Var.setImageResource(R.drawable.msg_link_folder);
        r1c.s(al4Var, i, null, mode);
        boolean z3 = wi6.a0;
        addView(al4Var, n6f.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        al4Var.setOnClickListener(new th3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        tx9 d02 = p0c.d0(p0c.v0(null, i3, false), 1, -1);
        n1c M3 = r1c.M(i3);
        imageView2.setBackground(d02);
        r1c.j(imageView2, d02, null, M3, null);
        r1c.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(wi6.M0(2131754834, null));
        addView(imageView2, n6f.d(40, 40.0f, (wi6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public vj7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.G.e(this.F);
        if (e > 0.0f) {
            int v0 = p0c.v0(null, p0c.X5, false);
            Paint paint = this.H;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(bm.M(12.0f) * e, 0.0f, bm.M(3.0f), p0c.p1(e, 301989888));
            float M = bm.M(8.0f) * e;
            float M2 = bm.M(12.0f) * e;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = p0c.h0.getAlpha();
            p0c.h0.setAlpha((int) ((1.0f - e) * alpha));
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(62.0f) : 0), getMeasuredHeight() - 1, p0c.h0);
            p0c.h0.setAlpha(alpha);
        }
        vj7 vj7Var = this.y;
        if (vj7Var != null) {
            boolean z = vj7Var.p;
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
        xxa xxaVar = this.a;
        xxaVar.setRightDrawableScale(i);
        xxaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDragging(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        invalidate();
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        this.h.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.c.setOnTouchListener(onTouchListener);
    }

    @Override // h0c
    public final void updateColors() {
        k0c k0cVar;
        try {
            xxa xxaVar = this.a;
            if (xxaVar != null) {
                int i = p0c.xi;
                k0cVar = ((e) this.I).resourceProvider;
                xxaVar.setEmojiColor(p0c.u0(i, k0cVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
