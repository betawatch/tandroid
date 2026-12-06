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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lk4 extends FrameLayout implements kvb {
    public ValueAnimator E;
    public boolean F;
    public final zm G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final tta a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final kk4 n;
    public boolean r;
    public final lf6 s;
    public boolean w;
    public float x;
    public wg7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        nvb nvbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new zm(this, 0L, 420L, n63.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = svb.Ji;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView, i, null, mode);
        imageView.setContentDescription(fg6.M0(2131750663, null));
        imageView.setClickable(true);
        byte b = 16;
        addView(imageView, n0f.d(48, 48.0f, (fg6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, n0f.d(20, 20.0f, (fg6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
        qwb.W(ttaVar, svb.G6, null);
        ttaVar.setTextSize(16);
        ttaVar.setMaxLines(1);
        ttaVar.setGravity((fg6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        qwb.x(this, drawable, i, null, mode);
        ttaVar.i(drawable);
        int i2 = svb.Di;
        nvbVar = ((e) filtersSetupActivity).resourceProvider;
        ttaVar.setEmojiColor(svb.w0(i2, nvbVar));
        boolean z = fg6.a0;
        addView(ttaVar, n0f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        qwb.X(textView, svb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(fg6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = fg6.a0;
        addView(textView, n0f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        lf6 lf6Var = new lf6();
        this.s = lf6Var;
        lf6Var.D = true;
        lf6Var.t = 2.0f;
        int i3 = svb.i6;
        int x0 = svb.x0(null, i3, false);
        lf6Var.g(svb.r1(0.4f, x0), svb.r1(1.0f, x0), svb.r1(0.9f, x0), svb.r1(1.7f, x0));
        int M = ul.M(1.0f);
        lf6Var.x.setStrokeWidth(M);
        lf6Var.j(40.0f);
        kk4 kk4Var = new kk4(this, context, M, (byte) 0);
        this.n = kk4Var;
        lf6Var.setCallback(kk4Var);
        kk4Var.setFocusable(false);
        kk4Var.setScaleType(scaleType);
        kg0 f0 = svb.f0(x0, 1, -1);
        mwb M2 = qwb.M(i3);
        kk4Var.setBackground(f0);
        qwb.j(kk4Var, f0, null, M2, null);
        qwb.s(kk4Var, i, null, mode);
        kk4Var.setContentDescription(fg6.M0(2131750662, null));
        kk4Var.setVisibility(8);
        kk4Var.setImageResource(R.drawable.msg_link_folder);
        qwb.s(kk4Var, i, null, mode);
        boolean z3 = fg6.a0;
        addView(kk4Var, n0f.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        kk4Var.setOnClickListener(new qj3(this, b));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        kg0 f02 = svb.f0(svb.x0(null, i3, false), 1, -1);
        mwb M3 = qwb.M(i3);
        imageView2.setBackground(f02);
        qwb.j(imageView2, f02, null, M3, null);
        qwb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(fg6.M0(2131754834, null));
        addView(imageView2, n0f.d(40, 40.0f, (fg6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public wg7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int x0 = svb.x0(null, svb.d6, false);
            Paint paint = this.H;
            paint.setColor(x0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(ul.M(12.0f) * d, 0.0f, ul.M(3.0f), svb.r1(d, 301989888));
            float M = ul.M(8.0f) * d;
            float M2 = ul.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = svb.j0.getAlpha();
            svb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(62.0f) : 0), getMeasuredHeight() - 1, svb.j0);
            svb.j0.setAlpha(alpha);
        }
        wg7 wg7Var = this.y;
        if (wg7Var != null) {
            boolean z = wg7Var.p;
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
        tta ttaVar = this.a;
        ttaVar.setRightDrawableScale(i);
        ttaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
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

    @Override // kvb
    public final void updateColors() {
        nvb nvbVar;
        try {
            tta ttaVar = this.a;
            if (ttaVar != null) {
                int i = svb.Di;
                nvbVar = ((e) this.I).resourceProvider;
                ttaVar.setEmojiColor(svb.w0(i, nvbVar));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
