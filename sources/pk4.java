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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pk4 extends FrameLayout implements bwb {
    public ValueAnimator E;
    public boolean F;
    public final fn G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final kua a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final ok4 n;
    public boolean r;
    public final pg6 s;
    public boolean w;
    public float x;
    public qh7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        ewb ewbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new fn(this, 0L, 420L, r63.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = jwb.Ji;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i, null, mode);
        imageView.setContentDescription(jh6.M0(2131750664, null));
        imageView.setClickable(true);
        addView(imageView, b1f.d(48, 48.0f, (jh6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, b1f.d(20, 20.0f, (jh6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        kuaVar.setPadding(0, am.M(4.0f), 0, am.M(4.0f));
        hxb.W(kuaVar, jwb.G6, null);
        kuaVar.setTextSize(16);
        kuaVar.setMaxLines(1);
        kuaVar.setGravity((jh6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        hxb.x(this, drawable, i, null, mode);
        kuaVar.i(drawable);
        int i2 = jwb.Di;
        ewbVar = ((e) filtersSetupActivity).resourceProvider;
        kuaVar.setEmojiColor(jwb.w0(i2, ewbVar));
        boolean z = jh6.a0;
        addView(kuaVar, b1f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        hxb.X(textView, jwb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(jh6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = jh6.a0;
        addView(textView, b1f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        pg6 pg6Var = new pg6();
        this.s = pg6Var;
        pg6Var.D = true;
        pg6Var.t = 2.0f;
        int i3 = jwb.i6;
        int x0 = jwb.x0(null, i3, false);
        pg6Var.g(jwb.r1(0.4f, x0), jwb.r1(1.0f, x0), jwb.r1(0.9f, x0), jwb.r1(1.7f, x0));
        int M = am.M(1.0f);
        pg6Var.x.setStrokeWidth(M);
        pg6Var.j(40.0f);
        ok4 ok4Var = new ok4(this, context, M, (byte) 0);
        this.n = ok4Var;
        pg6Var.setCallback(ok4Var);
        ok4Var.setFocusable(false);
        ok4Var.setScaleType(scaleType);
        pg0 f0 = jwb.f0(x0, 1, -1);
        dxb M2 = hxb.M(i3);
        ok4Var.setBackground(f0);
        hxb.j(ok4Var, f0, null, M2, null);
        hxb.s(ok4Var, i, null, mode);
        ok4Var.setContentDescription(jh6.M0(2131750663, null));
        ok4Var.setVisibility(8);
        ok4Var.setImageResource(R.drawable.msg_link_folder);
        hxb.s(ok4Var, i, null, mode);
        boolean z3 = jh6.a0;
        addView(ok4Var, b1f.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        ok4Var.setOnClickListener(new jh3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        pg0 f02 = jwb.f0(jwb.x0(null, i3, false), 1, -1);
        dxb M3 = hxb.M(i3);
        imageView2.setBackground(f02);
        hxb.j(imageView2, f02, null, M3, null);
        hxb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(jh6.M0(2131754834, null));
        addView(imageView2, b1f.d(40, 40.0f, (jh6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public qh7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int x0 = jwb.x0(null, jwb.d6, false);
            Paint paint = this.H;
            paint.setColor(x0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(am.M(12.0f) * d, 0.0f, am.M(3.0f), jwb.r1(d, 301989888));
            float M = am.M(8.0f) * d;
            float M2 = am.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = jwb.j0.getAlpha();
            jwb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(62.0f) : 0), getMeasuredHeight() - 1, jwb.j0);
            jwb.j0.setAlpha(alpha);
        }
        qh7 qh7Var = this.y;
        if (qh7Var != null) {
            boolean z = qh7Var.p;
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
        kua kuaVar = this.a;
        kuaVar.setRightDrawableScale(i);
        kuaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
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

    @Override // bwb
    public final void updateColors() {
        ewb ewbVar;
        try {
            kua kuaVar = this.a;
            if (kuaVar != null) {
                int i = jwb.Di;
                ewbVar = ((e) this.I).resourceProvider;
                kuaVar.setEmojiColor(jwb.w0(i, ewbVar));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
