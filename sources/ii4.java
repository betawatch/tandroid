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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ii4 extends FrameLayout implements qrb {
    public ValueAnimator E;
    public boolean F;
    public final mm G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final xpa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final hi4 n;
    public boolean r;
    public final dd6 s;
    public boolean w;
    public float x;
    public ke7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        trb trbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new mm(this, 0L, 420L, v43.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = xrb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView, i, null, mode);
        imageView.setContentDescription(xd6.M0(2131750662, null));
        imageView.setClickable(true);
        byte b = 16;
        addView(imageView, rwe.d(48, 48.0f, (xd6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, rwe.d(20, 20.0f, (xd6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setPadding(0, hl.M(4.0f), 0, hl.M(4.0f));
        vsb.W(xpaVar, xrb.G6, null);
        xpaVar.setTextSize(16);
        xpaVar.setMaxLines(1);
        xpaVar.setGravity((xd6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        vsb.x(this, drawable, i, null, mode);
        xpaVar.i(drawable);
        int i2 = xrb.Fi;
        trbVar = ((e) filtersSetupActivity).resourceProvider;
        xpaVar.setEmojiColor(xrb.v0(i2, trbVar));
        boolean z = xd6.a0;
        addView(xpaVar, rwe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        vsb.X(textView, xrb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(xd6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = xd6.a0;
        addView(textView, rwe.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        dd6 dd6Var = new dd6();
        this.s = dd6Var;
        dd6Var.D = true;
        dd6Var.t = 2.0f;
        int i3 = xrb.i6;
        int w0 = xrb.w0(null, i3, false);
        dd6Var.g(xrb.p1(0.4f, w0), xrb.p1(1.0f, w0), xrb.p1(0.9f, w0), xrb.p1(1.7f, w0));
        int M = hl.M(1.0f);
        dd6Var.x.setStrokeWidth(M);
        dd6Var.j(40.0f);
        hi4 hi4Var = new hi4(this, context, M, (byte) 0);
        this.n = hi4Var;
        dd6Var.setCallback(hi4Var);
        hi4Var.setFocusable(false);
        hi4Var.setScaleType(scaleType);
        hf0 f0 = xrb.f0(w0, 1, -1);
        rsb M2 = vsb.M(i3);
        hi4Var.setBackground(f0);
        vsb.j(hi4Var, f0, null, M2, null);
        vsb.s(hi4Var, i, null, mode);
        hi4Var.setContentDescription(xd6.M0(2131750661, null));
        hi4Var.setVisibility(8);
        hi4Var.setImageResource(R.drawable.msg_link_folder);
        vsb.s(hi4Var, i, null, mode);
        boolean z3 = xd6.a0;
        addView(hi4Var, rwe.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        hi4Var.setOnClickListener(new yh3(this, b));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        hf0 f02 = xrb.f0(xrb.w0(null, i3, false), 1, -1);
        rsb M3 = vsb.M(i3);
        imageView2.setBackground(f02);
        vsb.j(imageView2, f02, null, M3, null);
        vsb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(xd6.M0(2131754834, null));
        addView(imageView2, rwe.d(40, 40.0f, (xd6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ke7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int w0 = xrb.w0(null, xrb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(hl.M(12.0f) * d, 0.0f, hl.M(3.0f), xrb.p1(d, 301989888));
            float M = hl.M(8.0f) * d;
            float M2 = hl.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = xrb.j0.getAlpha();
            xrb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(62.0f) : 0), getMeasuredHeight() - 1, xrb.j0);
            xrb.j0.setAlpha(alpha);
        }
        ke7 ke7Var = this.y;
        if (ke7Var != null) {
            boolean z = ke7Var.p;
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
        xpa xpaVar = this.a;
        xpaVar.setRightDrawableScale(i);
        xpaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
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

    @Override // qrb
    public final void updateColors() {
        trb trbVar;
        try {
            xpa xpaVar = this.a;
            if (xpaVar != null) {
                int i = xrb.Fi;
                trbVar = ((e) this.I).resourceProvider;
                xpaVar.setEmojiColor(xrb.v0(i, trbVar));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
