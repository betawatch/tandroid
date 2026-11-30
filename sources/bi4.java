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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bi4 extends FrameLayout implements hqb {
    public ValueAnimator E;
    public boolean F;
    public final lm G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final qoa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final ai4 n;
    public boolean r;
    public final zb6 s;
    public boolean w;
    public float x;
    public id7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        kqb kqbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new lm(this, 0L, 420L, t43.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = pqb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i, null, mode);
        imageView.setContentDescription(sc6.M0(2131750662, null));
        imageView.setClickable(true);
        byte b = 16;
        addView(imageView, que.d(48, 48.0f, (sc6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, que.d(20, 20.0f, (sc6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        qoaVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        nrb.W(qoaVar, pqb.G6, null);
        qoaVar.setTextSize(16);
        qoaVar.setMaxLines(1);
        qoaVar.setGravity((sc6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        nrb.x(this, drawable, i, null, mode);
        qoaVar.i(drawable);
        int i2 = pqb.Fi;
        kqbVar = ((e) filtersSetupActivity).resourceProvider;
        qoaVar.setEmojiColor(pqb.v0(i2, kqbVar));
        boolean z = sc6.a0;
        addView(qoaVar, que.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        nrb.X(textView, pqb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(sc6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = sc6.a0;
        addView(textView, que.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        zb6 zb6Var = new zb6();
        this.s = zb6Var;
        zb6Var.D = true;
        zb6Var.t = 2.0f;
        int i3 = pqb.i6;
        int w0 = pqb.w0(null, i3, false);
        zb6Var.g(pqb.p1(0.4f, w0), pqb.p1(1.0f, w0), pqb.p1(0.9f, w0), pqb.p1(1.7f, w0));
        int M = gl.M(1.0f);
        zb6Var.x.setStrokeWidth(M);
        zb6Var.j(40.0f);
        ai4 ai4Var = new ai4(this, context, M, (byte) 0);
        this.n = ai4Var;
        zb6Var.setCallback(ai4Var);
        ai4Var.setFocusable(false);
        ai4Var.setScaleType(scaleType);
        hf0 f0 = pqb.f0(w0, 1, -1);
        jrb M2 = nrb.M(i3);
        ai4Var.setBackground(f0);
        nrb.j(ai4Var, f0, null, M2, null);
        nrb.s(ai4Var, i, null, mode);
        ai4Var.setContentDescription(sc6.M0(2131750661, null));
        ai4Var.setVisibility(8);
        ai4Var.setImageResource(R.drawable.msg_link_folder);
        nrb.s(ai4Var, i, null, mode);
        boolean z3 = sc6.a0;
        addView(ai4Var, que.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        ai4Var.setOnClickListener(new vh3(this, b));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        hf0 f02 = pqb.f0(pqb.w0(null, i3, false), 1, -1);
        jrb M3 = nrb.M(i3);
        imageView2.setBackground(f02);
        nrb.j(imageView2, f02, null, M3, null);
        nrb.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(sc6.M0(2131754834, null));
        addView(imageView2, que.d(40, 40.0f, (sc6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public id7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int w0 = pqb.w0(null, pqb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(gl.M(12.0f) * d, 0.0f, gl.M(3.0f), pqb.p1(d, 301989888));
            float M = gl.M(8.0f) * d;
            float M2 = gl.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = pqb.j0.getAlpha();
            pqb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(62.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
            pqb.j0.setAlpha(alpha);
        }
        id7 id7Var = this.y;
        if (id7Var != null) {
            boolean z = id7Var.p;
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
        qoa qoaVar = this.a;
        qoaVar.setRightDrawableScale(i);
        qoaVar.invalidate();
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

    @Override // hqb
    public final void updateColors() {
        kqb kqbVar;
        try {
            qoa qoaVar = this.a;
            if (qoaVar != null) {
                int i = pqb.Fi;
                kqbVar = ((e) this.I).resourceProvider;
                qoaVar.setEmojiColor(pqb.v0(i, kqbVar));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
