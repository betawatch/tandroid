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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sp4 extends FrameLayout implements ypd {
    public ValueAnimator H;
    public boolean I;
    public final go J;
    public final Paint K;
    public final /* synthetic */ FiltersSetupActivity L;
    public final j4b a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final rp4 n;
    public boolean r;
    public final un6 s;
    public boolean w;
    public float x;
    public cp7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        bqd bqdVar;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new go(this, 0L, 420L, c93.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = fqd.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView, i, null, mode);
        imageView.setContentDescription(oo6.M0(2131750628, null));
        imageView.setClickable(true);
        addView(imageView, hyg.d(48, 48.0f, (oo6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, hyg.d(20, 20.0f, (oo6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.a = j4bVar;
        j4bVar.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        hrd.W(j4bVar, fqd.A6, null);
        j4bVar.setTextSize(16);
        j4bVar.setMaxLines(1);
        j4bVar.setGravity((oo6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        hrd.x(this, drawable, i, null, mode);
        j4bVar.i(drawable);
        int i2 = fqd.xi;
        bqdVar = ((e) filtersSetupActivity).resourceProvider;
        j4bVar.setEmojiColor(fqd.u0(i2, bqdVar));
        boolean z = oo6.a0;
        addView(j4bVar, hyg.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        hrd.X(textView, fqd.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(oo6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = oo6.a0;
        addView(textView, hyg.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        un6 un6Var = new un6();
        this.s = un6Var;
        un6Var.D = true;
        un6Var.t = 2.0f;
        int i3 = fqd.c6;
        int v0 = fqd.v0(null, i3, false);
        un6Var.h(fqd.q1(0.4f, v0), fqd.q1(1.0f, v0), fqd.q1(0.9f, v0), fqd.q1(1.7f, v0));
        int M = an.M(1.0f);
        un6Var.x.setStrokeWidth(M);
        un6Var.k(40.0f);
        rp4 rp4Var = new rp4(this, context, M, (byte) 0);
        this.n = rp4Var;
        un6Var.setCallback(rp4Var);
        rp4Var.setFocusable(false);
        rp4Var.setScaleType(scaleType);
        f3a d0 = fqd.d0(v0, 1, -1);
        drd M2 = hrd.M(i3);
        rp4Var.setBackground(d0);
        hrd.j(rp4Var, d0, null, M2, null);
        hrd.s(rp4Var, i, null, mode);
        rp4Var.setContentDescription(oo6.M0(2131750627, null));
        rp4Var.setVisibility(8);
        rp4Var.setImageResource(R.drawable.msg_link_folder);
        hrd.s(rp4Var, i, null, mode);
        boolean z3 = oo6.a0;
        addView(rp4Var, hyg.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        rp4Var.setOnClickListener(new ok3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        f3a d02 = fqd.d0(fqd.v0(null, i3, false), 1, -1);
        drd M3 = hrd.M(i3);
        imageView2.setBackground(d02);
        hrd.j(imageView2, d02, null, M3, null);
        hrd.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(oo6.M0(2131754834, null));
        addView(imageView2, hyg.d(40, 40.0f, (oo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public cp7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.J.e(this.I);
        if (e > 0.0f) {
            int v0 = fqd.v0(null, fqd.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(an.M(12.0f) * e, 0.0f, an.M(3.0f), fqd.q1(e, 301989888));
            float M = an.M(8.0f) * e;
            float M2 = an.M(12.0f) * e;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = fqd.h0.getAlpha();
            fqd.h0.setAlpha((int) ((1.0f - e) * alpha));
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(62.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
            fqd.h0.setAlpha(alpha);
        }
        cp7 cp7Var = this.y;
        if (cp7Var != null) {
            boolean z = cp7Var.p;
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
        j4b j4bVar = this.a;
        j4bVar.setRightDrawableScale(i);
        j4bVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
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

    @Override // ypd
    public final void updateColors() {
        bqd bqdVar;
        try {
            j4b j4bVar = this.a;
            if (j4bVar != null) {
                int i = fqd.xi;
                bqdVar = ((e) this.L).resourceProvider;
                j4bVar.setEmojiColor(fqd.u0(i, bqdVar));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
