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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aq4 extends FrameLayout implements w6c {
    public ValueAnimator H;
    public boolean I;
    public final io J;
    public final Paint K;
    public final /* synthetic */ FiltersSetupActivity L;
    public final q4b a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final zp4 n;
    public boolean r;
    public final ao6 s;
    public boolean w;
    public float x;
    public ip7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        z6c z6cVar;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new io(this, 0L, 420L, k93.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = d7c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView, i, null, mode);
        imageView.setContentDescription(uo6.M0(2131750628, null));
        imageView.setClickable(true);
        addView(imageView, eff.d(48, 48.0f, (uo6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, eff.d(20, 20.0f, (uo6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        f8c.W(q4bVar, d7c.A6, null);
        q4bVar.setTextSize(16);
        q4bVar.setMaxLines(1);
        q4bVar.setGravity((uo6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        f8c.x(this, drawable, i, null, mode);
        q4bVar.i(drawable);
        int i2 = d7c.xi;
        z6cVar = ((e) filtersSetupActivity).resourceProvider;
        q4bVar.setEmojiColor(d7c.u0(i2, z6cVar));
        boolean z = uo6.a0;
        addView(q4bVar, eff.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        f8c.X(textView, d7c.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(uo6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = uo6.a0;
        addView(textView, eff.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        ao6 ao6Var = new ao6();
        this.s = ao6Var;
        ao6Var.D = true;
        ao6Var.t = 2.0f;
        int i3 = d7c.c6;
        int v0 = d7c.v0(null, i3, false);
        ao6Var.h(d7c.q1(0.4f, v0), d7c.q1(1.0f, v0), d7c.q1(0.9f, v0), d7c.q1(1.7f, v0));
        int M = cn.M(1.0f);
        ao6Var.x.setStrokeWidth(M);
        ao6Var.k(40.0f);
        zp4 zp4Var = new zp4(this, context, M, (byte) 0);
        this.n = zp4Var;
        ao6Var.setCallback(zp4Var);
        zp4Var.setFocusable(false);
        zp4Var.setScaleType(scaleType);
        k3a d0 = d7c.d0(v0, 1, -1);
        b8c M2 = f8c.M(i3);
        zp4Var.setBackground(d0);
        f8c.j(zp4Var, d0, null, M2, null);
        f8c.s(zp4Var, i, null, mode);
        zp4Var.setContentDescription(uo6.M0(2131750627, null));
        zp4Var.setVisibility(8);
        zp4Var.setImageResource(R.drawable.msg_link_folder);
        f8c.s(zp4Var, i, null, mode);
        boolean z3 = uo6.a0;
        addView(zp4Var, eff.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        zp4Var.setOnClickListener(new vk3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        k3a d02 = d7c.d0(d7c.v0(null, i3, false), 1, -1);
        b8c M3 = f8c.M(i3);
        imageView2.setBackground(d02);
        f8c.j(imageView2, d02, null, M3, null);
        f8c.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(uo6.M0(2131754834, null));
        addView(imageView2, eff.d(40, 40.0f, (uo6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ip7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.J.e(this.I);
        if (e > 0.0f) {
            int v0 = d7c.v0(null, d7c.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(cn.M(12.0f) * e, 0.0f, cn.M(3.0f), d7c.q1(e, 301989888));
            float M = cn.M(8.0f) * e;
            float M2 = cn.M(12.0f) * e;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = d7c.h0.getAlpha();
            d7c.h0.setAlpha((int) ((1.0f - e) * alpha));
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(62.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
            d7c.h0.setAlpha(alpha);
        }
        ip7 ip7Var = this.y;
        if (ip7Var != null) {
            boolean z = ip7Var.p;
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
        q4b q4bVar = this.a;
        q4bVar.setRightDrawableScale(i);
        q4bVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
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

    @Override // w6c
    public final void updateColors() {
        z6c z6cVar;
        try {
            q4b q4bVar = this.a;
            if (q4bVar != null) {
                int i = d7c.xi;
                z6cVar = ((e) this.L).resourceProvider;
                q4bVar.setEmojiColor(d7c.u0(i, z6cVar));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
