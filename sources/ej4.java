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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ej4 extends FrameLayout implements xsb {
    public ValueAnimator E;
    public boolean F;
    public final lm G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final era a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final dj4 n;
    public boolean r;
    public final ae6 s;
    public boolean w;
    public float x;
    public lf7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        atb atbVar;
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
        int i = etb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView, i, null, mode);
        imageView.setContentDescription(ue6.M0(2131750662, null));
        imageView.setClickable(true);
        byte b = 16;
        addView(imageView, vxe.d(48, 48.0f, (ue6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, vxe.d(20, 20.0f, (ue6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        era eraVar = new era(context);
        this.a = eraVar;
        eraVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        cub.W(eraVar, etb.G6, null);
        eraVar.setTextSize(16);
        eraVar.setMaxLines(1);
        eraVar.setGravity((ue6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        cub.x(this, drawable, i, null, mode);
        eraVar.i(drawable);
        int i2 = etb.Fi;
        atbVar = ((e) filtersSetupActivity).resourceProvider;
        eraVar.setEmojiColor(etb.v0(i2, atbVar));
        boolean z = ue6.a0;
        addView(eraVar, vxe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        cub.X(textView, etb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(ue6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = ue6.a0;
        addView(textView, vxe.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        ae6 ae6Var = new ae6();
        this.s = ae6Var;
        ae6Var.D = true;
        ae6Var.t = 2.0f;
        int i3 = etb.i6;
        int w0 = etb.w0(null, i3, false);
        ae6Var.g(etb.p1(0.4f, w0), etb.p1(1.0f, w0), etb.p1(0.9f, w0), etb.p1(1.7f, w0));
        int M = gl.M(1.0f);
        ae6Var.x.setStrokeWidth(M);
        ae6Var.j(40.0f);
        dj4 dj4Var = new dj4(this, context, M, (byte) 0);
        this.n = dj4Var;
        ae6Var.setCallback(dj4Var);
        dj4Var.setFocusable(false);
        dj4Var.setScaleType(scaleType);
        rf0 f0 = etb.f0(w0, 1, -1);
        ytb M2 = cub.M(i3);
        dj4Var.setBackground(f0);
        cub.j(dj4Var, f0, null, M2, null);
        cub.s(dj4Var, i, null, mode);
        dj4Var.setContentDescription(ue6.M0(2131750661, null));
        dj4Var.setVisibility(8);
        dj4Var.setImageResource(R.drawable.msg_link_folder);
        cub.s(dj4Var, i, null, mode);
        boolean z3 = ue6.a0;
        addView(dj4Var, vxe.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        dj4Var.setOnClickListener(new ri3(this, b));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        rf0 f02 = etb.f0(etb.w0(null, i3, false), 1, -1);
        ytb M3 = cub.M(i3);
        imageView2.setBackground(f02);
        cub.j(imageView2, f02, null, M3, null);
        cub.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(ue6.M0(2131754834, null));
        addView(imageView2, vxe.d(40, 40.0f, (ue6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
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
            int w0 = etb.w0(null, etb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(gl.M(12.0f) * d, 0.0f, gl.M(3.0f), etb.p1(d, 301989888));
            float M = gl.M(8.0f) * d;
            float M2 = gl.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = etb.j0.getAlpha();
            etb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(62.0f) : 0), getMeasuredHeight() - 1, etb.j0);
            etb.j0.setAlpha(alpha);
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
        era eraVar = this.a;
        eraVar.setRightDrawableScale(i);
        eraVar.invalidate();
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

    @Override // xsb
    public final void updateColors() {
        atb atbVar;
        try {
            era eraVar = this.a;
            if (eraVar != null) {
                int i = etb.Fi;
                atbVar = ((e) this.I).resourceProvider;
                eraVar.setEmojiColor(etb.v0(i, atbVar));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
