// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class tbb extends FrameLayout {
    public final ux5 a;
    public final eh0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final sd0 n;
    public final jgb r;
    public final ule s;
    public qbb w;
    public final dxb x;
    public boolean y;

    public tbb(Context context, dxb dxbVar, ule uleVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new sd0((ule) null);
        this.r = new jgb(null, false);
        this.x = dxbVar;
        this.s = uleVar;
        ux5 ux5Var = new ux5(this, context, uleVar, (byte) 1);
        this.a = ux5Var;
        setClipChildren(false);
        boolean z = fj6.a0;
        addView(ux5Var, euh.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = y69.j(context, 0);
        eh0 eh0Var = new eh0(context, (byte) 5);
        this.b = eh0Var;
        ex7.i(eh0Var);
        eh0Var.setTypeface(nm.o());
        eh0Var.setTextSize(16);
        eh0Var.setMaxLines(1);
        eh0Var.setTextColor(-16777216);
        eh0Var.setGravity(fj6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (fj6.a0) {
            j.addView(textView, euh.r(-2, -2, 80));
            j.addView(eh0Var, euh.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(eh0Var, euh.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, euh.r(-2, -2, 80));
        }
        linearLayout.addView(j, euh.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-16777216);
        textView2.setLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView3 = new TextView(context);
        this.d = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(-16777216);
        textView3.setGravity(16);
        TextView textView4 = new TextView(context);
        this.f = textView4;
        textView4.setTextSize(1, 13.0f);
        textView4.setTextColor(-16777216);
        textView4.setGravity(16);
        LinearLayout j2 = y69.j(context, 0);
        if (fj6.a0) {
            j2.addView(textView3, euh.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, euh.r(-2, -2, 16));
            j2.addView(textView2, euh.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, euh.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, euh.r(-2, -2, 16));
            j2.addView(textView3, euh.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, euh.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = fj6.a0;
        addView(linearLayout, euh.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = yle.d5;
        ane.W(eh0Var, i, null);
        ane.X(textView, i, null);
        int i2 = yle.u6;
        ane.X(textView2, i2, null);
        ane.X(textView3, i2, null);
        ane.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        ane.x(textView3, mutate2, i2, null, mode);
        wo2 wo2Var = new wo2(null, mutate, 0, nm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        wo2Var.h = intrinsicWidth;
        wo2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(wo2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(nm.M(2.0f));
        wo2 wo2Var2 = new wo2(null, mutate2, 0, nm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        wo2Var2.h = intrinsicWidth2;
        wo2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(wo2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(nm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = yle.u0(yle.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (fj6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(nm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public cg0 getImageView() {
        return this.a;
    }

    public qbb getPostInfo() {
        return this.w;
    }

    public jgb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(mbb mbbVar) {
        k2d k2dVar = mbbVar.a;
        sd0 sd0Var = this.n;
        sd0Var.p(k2dVar);
        k2d k2dVar2 = mbbVar.a;
        ux5 ux5Var = this.a;
        ux5Var.g(k2dVar2, sd0Var);
        ux5Var.setRoundRadius(nm.M(46.0f) >> 1);
        this.b.k(mbbVar.a.first_name);
        this.e.setText(mbbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
