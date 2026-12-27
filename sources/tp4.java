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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tp4 extends FrameLayout implements hrd {
    public ValueAnimator H;
    public boolean I;
    public final go J;
    public final Paint K;
    public final /* synthetic */ FiltersSetupActivity L;
    public final i5b a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final sp4 n;
    public boolean r;
    public final wn6 s;
    public boolean w;
    public float x;
    public qp7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        krd krdVar;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new go(this, 0L, 420L, d93.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = ord.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView, i, null, mode);
        imageView.setContentDescription(qo6.M0(2131750628, null));
        imageView.setClickable(true);
        addView(imageView, tzg.d(48, 48.0f, (qo6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, tzg.d(20, 20.0f, (qo6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        i5bVar.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        qsd.W(i5bVar, ord.A6, null);
        i5bVar.setTextSize(16);
        i5bVar.setMaxLines(1);
        i5bVar.setGravity((qo6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        qsd.x(this, drawable, i, null, mode);
        i5bVar.i(drawable);
        int i2 = ord.xi;
        krdVar = ((e) filtersSetupActivity).resourceProvider;
        i5bVar.setEmojiColor(ord.u0(i2, krdVar));
        boolean z = qo6.a0;
        addView(i5bVar, tzg.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        qsd.X(textView, ord.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(qo6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = qo6.a0;
        addView(textView, tzg.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        wn6 wn6Var = new wn6();
        this.s = wn6Var;
        wn6Var.D = true;
        wn6Var.t = 2.0f;
        int i3 = ord.c6;
        int v0 = ord.v0(null, i3, false);
        wn6Var.h(ord.q1(0.4f, v0), ord.q1(1.0f, v0), ord.q1(0.9f, v0), ord.q1(1.7f, v0));
        int M = an.M(1.0f);
        wn6Var.x.setStrokeWidth(M);
        wn6Var.k(40.0f);
        sp4 sp4Var = new sp4(this, context, M, (byte) 0);
        this.n = sp4Var;
        wn6Var.setCallback(sp4Var);
        sp4Var.setFocusable(false);
        sp4Var.setScaleType(scaleType);
        e4a d0 = ord.d0(v0, 1, -1);
        msd M2 = qsd.M(i3);
        sp4Var.setBackground(d0);
        qsd.j(sp4Var, d0, null, M2, null);
        qsd.s(sp4Var, i, null, mode);
        sp4Var.setContentDescription(qo6.M0(2131750627, null));
        sp4Var.setVisibility(8);
        sp4Var.setImageResource(R.drawable.msg_link_folder);
        qsd.s(sp4Var, i, null, mode);
        boolean z3 = qo6.a0;
        addView(sp4Var, tzg.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        sp4Var.setOnClickListener(new pk3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        e4a d02 = ord.d0(ord.v0(null, i3, false), 1, -1);
        msd M3 = qsd.M(i3);
        imageView2.setBackground(d02);
        qsd.j(imageView2, d02, null, M3, null);
        qsd.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(qo6.M0(2131754834, null));
        addView(imageView2, tzg.d(40, 40.0f, (qo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public qp7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.J.e(this.I);
        if (e > 0.0f) {
            int v0 = ord.v0(null, ord.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(an.M(12.0f) * e, 0.0f, an.M(3.0f), ord.q1(e, 301989888));
            float M = an.M(8.0f) * e;
            float M2 = an.M(12.0f) * e;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = ord.h0.getAlpha();
            ord.h0.setAlpha((int) ((1.0f - e) * alpha));
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(62.0f) : 0), getMeasuredHeight() - 1, ord.h0);
            ord.h0.setAlpha(alpha);
        }
        qp7 qp7Var = this.y;
        if (qp7Var != null) {
            boolean z = qp7Var.p;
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
        i5b i5bVar = this.a;
        i5bVar.setRightDrawableScale(i);
        i5bVar.invalidate();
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

    @Override // hrd
    public final void updateColors() {
        krd krdVar;
        try {
            i5b i5bVar = this.a;
            if (i5bVar != null) {
                int i = ord.xi;
                krdVar = ((e) this.L).resourceProvider;
                i5bVar.setEmojiColor(ord.u0(i, krdVar));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
