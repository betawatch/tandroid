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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fj4 extends FrameLayout implements vsb {
    public ValueAnimator E;
    public boolean F;
    public final lm G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final dra a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final ej4 n;
    public boolean r;
    public final be6 s;
    public boolean w;
    public float x;
    public lf7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        ysb ysbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new lm(this, 0L, 420L, q53.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = ctb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        aub.s(imageView, i, null, mode);
        imageView.setContentDescription(ve6.M0(2131750662, null));
        imageView.setClickable(true);
        byte b = 16;
        addView(imageView, uxe.d(48, 48.0f, (ve6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, uxe.d(20, 20.0f, (ve6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        dra draVar = new dra(context);
        this.a = draVar;
        draVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        aub.W(draVar, ctb.G6, null);
        draVar.setTextSize(16);
        draVar.setMaxLines(1);
        draVar.setGravity((ve6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        aub.x(this, drawable, i, null, mode);
        draVar.i(drawable);
        int i2 = ctb.Fi;
        ysbVar = ((e) filtersSetupActivity).resourceProvider;
        draVar.setEmojiColor(ctb.v0(i2, ysbVar));
        boolean z = ve6.a0;
        addView(draVar, uxe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        aub.X(textView, ctb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(ve6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = ve6.a0;
        addView(textView, uxe.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        be6 be6Var = new be6();
        this.s = be6Var;
        be6Var.D = true;
        be6Var.t = 2.0f;
        int i3 = ctb.i6;
        int w0 = ctb.w0(null, i3, false);
        be6Var.g(ctb.p1(0.4f, w0), ctb.p1(1.0f, w0), ctb.p1(0.9f, w0), ctb.p1(1.7f, w0));
        int M = gl.M(1.0f);
        be6Var.x.setStrokeWidth(M);
        be6Var.j(40.0f);
        ej4 ej4Var = new ej4(this, context, M, (byte) 0);
        this.n = ej4Var;
        be6Var.setCallback(ej4Var);
        ej4Var.setFocusable(false);
        ej4Var.setScaleType(scaleType);
        rf0 f0 = ctb.f0(w0, 1, -1);
        wtb M2 = aub.M(i3);
        ej4Var.setBackground(f0);
        aub.j(ej4Var, f0, null, M2, null);
        aub.s(ej4Var, i, null, mode);
        ej4Var.setContentDescription(ve6.M0(2131750661, null));
        ej4Var.setVisibility(8);
        ej4Var.setImageResource(R.drawable.msg_link_folder);
        aub.s(ej4Var, i, null, mode);
        boolean z3 = ve6.a0;
        addView(ej4Var, uxe.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        ej4Var.setOnClickListener(new ri3(this, b));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        rf0 f02 = ctb.f0(ctb.w0(null, i3, false), 1, -1);
        wtb M3 = aub.M(i3);
        imageView2.setBackground(f02);
        aub.j(imageView2, f02, null, M3, null);
        aub.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(ve6.M0(2131754834, null));
        addView(imageView2, uxe.d(40, 40.0f, (ve6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public lf7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int w0 = ctb.w0(null, ctb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(gl.M(12.0f) * d, 0.0f, gl.M(3.0f), ctb.p1(d, 301989888));
            float M = gl.M(8.0f) * d;
            float M2 = gl.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = ctb.j0.getAlpha();
            ctb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(62.0f) : 0), getMeasuredHeight() - 1, ctb.j0);
            ctb.j0.setAlpha(alpha);
        }
        lf7 lf7Var = this.y;
        if (lf7Var != null) {
            boolean z = lf7Var.p;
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
        dra draVar = this.a;
        draVar.setRightDrawableScale(i);
        draVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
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

    @Override // vsb
    public final void updateColors() {
        ysb ysbVar;
        try {
            dra draVar = this.a;
            if (draVar != null) {
                int i = ctb.Fi;
                ysbVar = ((e) this.I).resourceProvider;
                draVar.setEmojiColor(ctb.v0(i, ysbVar));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
