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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class uza extends FrameLayout {
    public final ls5 a;
    public final xg0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final md0 n;
    public final a4b r;
    public final ave s;
    public rza w;
    public final nlb x;
    public boolean y;

    public uza(Context context, nlb nlbVar, ave aveVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new md0((ave) null);
        this.r = new a4b(null, false);
        this.x = nlbVar;
        this.s = aveVar;
        ls5 ls5Var = new ls5(this, context, aveVar, (byte) 2);
        this.a = ls5Var;
        setClipChildren(false);
        boolean z = md6.a0;
        addView(ls5Var, f2i.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = s98.j(context, 0);
        xg0 xg0Var = new xg0(context, (byte) 5);
        this.b = xg0Var;
        jq7.i(xg0Var);
        xg0Var.setTypeface(pm.o());
        xg0Var.setTextSize(16);
        xg0Var.setMaxLines(1);
        xg0Var.setTextColor(-16777216);
        xg0Var.setGravity(md6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (md6.a0) {
            j.addView(textView, f2i.r(-2, -2, 80));
            j.addView(xg0Var, f2i.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(xg0Var, f2i.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, f2i.r(-2, -2, 80));
        }
        linearLayout.addView(j, f2i.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = s98.j(context, 0);
        if (md6.a0) {
            j2.addView(textView3, f2i.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, f2i.r(-2, -2, 16));
            j2.addView(textView2, f2i.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, f2i.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, f2i.r(-2, -2, 16));
            j2.addView(textView3, f2i.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, f2i.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = md6.a0;
        addView(linearLayout, f2i.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = eve.d5;
        fwe.W(xg0Var, i, null);
        fwe.X(textView, i, null);
        int i2 = eve.u6;
        fwe.X(textView2, i2, null);
        fwe.X(textView3, i2, null);
        fwe.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        fwe.x(textView3, mutate2, i2, null, mode);
        mm2 mm2Var = new mm2(null, mutate, 0, pm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        mm2Var.h = intrinsicWidth;
        mm2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(mm2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(pm.M(2.0f));
        mm2 mm2Var2 = new mm2(null, mutate2, 0, pm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        mm2Var2.h = intrinsicWidth2;
        mm2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(mm2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(pm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = eve.u0(eve.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (md6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(pm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public vf0 getImageView() {
        return this.a;
    }

    public rza getPostInfo() {
        return this.w;
    }

    public a4b getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(nza nzaVar) {
        w8d w8dVar = nzaVar.a;
        md0 md0Var = this.n;
        md0Var.p(w8dVar);
        w8d w8dVar2 = nzaVar.a;
        ls5 ls5Var = this.a;
        ls5Var.h(w8dVar2, md0Var);
        ls5Var.setRoundRadius(pm.M(46.0f) >> 1);
        this.b.k(nzaVar.a.first_name);
        this.e.setText(nzaVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
