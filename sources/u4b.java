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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class u4b extends FrameLayout {
    public final ku5 a;
    public final yg0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final nd0 n;
    public final f9b r;
    public final wue s;
    public r4b w;
    public final lqb x;
    public boolean y;

    public u4b(Context context, lqb lqbVar, wue wueVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new nd0((wue) null);
        this.r = new f9b(null, false);
        this.x = lqbVar;
        this.s = wueVar;
        ku5 ku5Var = new ku5(this, context, wueVar, (byte) 2);
        this.a = ku5Var;
        setClipChildren(false);
        boolean z = rf6.a0;
        addView(ku5Var, g2i.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dd8.j(context, 0);
        yg0 yg0Var = new yg0(context, (byte) 5);
        this.b = yg0Var;
        ws7.i(yg0Var);
        yg0Var.setTypeface(pm.o());
        yg0Var.setTextSize(16);
        yg0Var.setMaxLines(1);
        yg0Var.setTextColor(-16777216);
        yg0Var.setGravity(rf6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (rf6.a0) {
            j.addView(textView, g2i.r(-2, -2, 80));
            j.addView(yg0Var, g2i.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(yg0Var, g2i.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, g2i.r(-2, -2, 80));
        }
        linearLayout.addView(j, g2i.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = dd8.j(context, 0);
        if (rf6.a0) {
            j2.addView(textView3, g2i.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, g2i.r(-2, -2, 16));
            j2.addView(textView2, g2i.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, g2i.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, g2i.r(-2, -2, 16));
            j2.addView(textView3, g2i.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, g2i.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = rf6.a0;
        addView(linearLayout, g2i.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = ave.d5;
        bwe.W(yg0Var, i, null);
        bwe.X(textView, i, null);
        int i2 = ave.u6;
        bwe.X(textView2, i2, null);
        bwe.X(textView3, i2, null);
        bwe.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        bwe.x(textView3, mutate2, i2, null, mode);
        in2 in2Var = new in2(null, mutate, 0, pm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        in2Var.h = intrinsicWidth;
        in2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(in2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(pm.M(2.0f));
        in2 in2Var2 = new in2(null, mutate2, 0, pm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        in2Var2.h = intrinsicWidth2;
        in2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(in2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(pm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = ave.u0(ave.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (rf6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(pm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public wf0 getImageView() {
        return this.a;
    }

    public r4b getPostInfo() {
        return this.w;
    }

    public f9b getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(n4b n4bVar) {
        s8d s8dVar = n4bVar.a;
        nd0 nd0Var = this.n;
        nd0Var.p(s8dVar);
        s8d s8dVar2 = n4bVar.a;
        ku5 ku5Var = this.a;
        ku5Var.g(s8dVar2, nd0Var);
        ku5Var.setRoundRadius(pm.M(46.0f) >> 1);
        this.b.k(n4bVar.a.first_name);
        this.e.setText(n4bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
