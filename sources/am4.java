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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class am4 extends FrameLayout implements rle {
    public ValueAnimator H;
    public boolean I;
    public final sn J;
    public final Paint K;
    public final /* synthetic */ FiltersSetupActivity L;
    public final bwa a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final zl4 n;
    public boolean r;
    public final uh6 s;
    public boolean w;
    public float x;
    public sj7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        ule uleVar;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new sn(this, 0L, 420L, i63.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = yle.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i, null, mode);
        imageView.setContentDescription(fj6.M0(2131750628, null));
        imageView.setClickable(true);
        addView(imageView, euh.d(48, 48.0f, (fj6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, euh.d(20, 20.0f, (fj6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        bwaVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        ane.W(bwaVar, yle.A6, null);
        bwaVar.setTextSize(16);
        bwaVar.setMaxLines(1);
        bwaVar.setGravity((fj6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        ane.x(this, drawable, i, null, mode);
        bwaVar.i(drawable);
        int i2 = yle.xi;
        uleVar = ((e) filtersSetupActivity).resourceProvider;
        bwaVar.setEmojiColor(yle.u0(i2, uleVar));
        boolean z = fj6.a0;
        addView(bwaVar, euh.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ane.X(textView, yle.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(fj6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = fj6.a0;
        addView(textView, euh.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        uh6 uh6Var = new uh6();
        this.s = uh6Var;
        uh6Var.D = true;
        uh6Var.t = 2.0f;
        int i3 = yle.c6;
        int v0 = yle.v0(null, i3, false);
        uh6Var.g(yle.q1(0.4f, v0), yle.q1(1.0f, v0), yle.q1(0.9f, v0), yle.q1(1.7f, v0));
        int M = nm.M(1.0f);
        uh6Var.x.setStrokeWidth(M);
        uh6Var.j(40.0f);
        zl4 zl4Var = new zl4(this, context, M, (byte) 0);
        this.n = zl4Var;
        uh6Var.setCallback(zl4Var);
        zl4Var.setFocusable(false);
        zl4Var.setScaleType(scaleType);
        qw9 d0 = yle.d0(v0, 1, -1);
        wme M2 = ane.M(i3);
        zl4Var.setBackground(d0);
        ane.j(zl4Var, d0, null, M2, null);
        ane.s(zl4Var, i, null, mode);
        zl4Var.setContentDescription(fj6.M0(2131750627, null));
        zl4Var.setVisibility(8);
        zl4Var.setImageResource(R.drawable.msg_link_folder);
        ane.s(zl4Var, i, null, mode);
        boolean z3 = fj6.a0;
        addView(zl4Var, euh.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        zl4Var.setOnClickListener(new uh3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        qw9 d02 = yle.d0(yle.v0(null, i3, false), 1, -1);
        wme M3 = ane.M(i3);
        imageView2.setBackground(d02);
        ane.j(imageView2, d02, null, M3, null);
        ane.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(fj6.M0(2131754834, null));
        addView(imageView2, euh.d(40, 40.0f, (fj6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public sj7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.J.e(this.I);
        if (e > 0.0f) {
            int v0 = yle.v0(null, yle.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(nm.M(12.0f) * e, 0.0f, nm.M(3.0f), yle.q1(e, 301989888));
            float M = nm.M(8.0f) * e;
            float M2 = nm.M(12.0f) * e;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = yle.h0.getAlpha();
            yle.h0.setAlpha((int) ((1.0f - e) * alpha));
            canvas.drawLine(fj6.a0 ? 0.0f : nm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(62.0f) : 0), getMeasuredHeight() - 1, yle.h0);
            yle.h0.setAlpha(alpha);
        }
        sj7 sj7Var = this.y;
        if (sj7Var != null) {
            boolean z = sj7Var.p;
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
        bwa bwaVar = this.a;
        bwaVar.setRightDrawableScale(i);
        bwaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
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

    @Override // rle
    public final void updateColors() {
        ule uleVar;
        try {
            bwa bwaVar = this.a;
            if (bwaVar != null) {
                int i = yle.xi;
                uleVar = ((e) this.L).resourceProvider;
                bwaVar.setEmojiColor(yle.u0(i, uleVar));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
