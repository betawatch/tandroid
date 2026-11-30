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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class t5b extends FrameLayout {
    public final r5b a;
    public final s5b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final rb0 n;
    public final mab r;
    public final trb s;
    public n5b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public t5b(Context context, TLRPC.ChatFull chatFull, trb trbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new rb0((trb) null);
        this.r = new mab(null, false);
        this.x = chatFull;
        this.s = trbVar;
        r5b r5bVar = new r5b(this, context, trbVar);
        this.a = r5bVar;
        setClipChildren(false);
        boolean z = xd6.a0;
        addView(r5bVar, rwe.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i = jl9.i(context, 0);
        s5b s5bVar = new s5b(context);
        this.b = s5bVar;
        lq7.i(s5bVar);
        s5bVar.setTypeface(hl.o());
        s5bVar.setTextSize(16);
        s5bVar.setMaxLines(1);
        s5bVar.setTextColor(-16777216);
        s5bVar.setGravity(xd6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (xd6.a0) {
            i.addView(textView, rwe.r(-2, -2, 80));
            i.addView(s5bVar, rwe.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            i.addView(s5bVar, rwe.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i.addView(textView, rwe.r(-2, -2, 80));
        }
        linearLayout.addView(i, rwe.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i2 = jl9.i(context, 0);
        if (xd6.a0) {
            i2.addView(textView3, rwe.t(-2, -2, 16, 0, 0, 10, 0));
            i2.addView(textView4, rwe.r(-2, -2, 16));
            i2.addView(textView2, rwe.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            i2.addView(textView2, rwe.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i2.addView(textView4, rwe.r(-2, -2, 16));
            i2.addView(textView3, rwe.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(i2, rwe.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = xd6.a0;
        addView(linearLayout, rwe.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i3 = xrb.j5;
        vsb.W(s5bVar, i3, null);
        vsb.X(textView, i3, null);
        int i4 = xrb.A6;
        vsb.X(textView2, i4, null);
        vsb.X(textView3, i4, null);
        vsb.X(textView4, i4, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.x(textView4, mutate, i4, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        vsb.x(textView3, mutate2, i4, null, mode);
        jn2 jn2Var = new jn2(null, mutate, 0, hl.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        jn2Var.h = intrinsicWidth;
        jn2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(jn2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(hl.M(2.0f));
        jn2 jn2Var2 = new jn2(null, mutate2, 0, hl.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        jn2Var2.h = intrinsicWidth2;
        jn2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(jn2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(hl.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = xrb.v0(xrb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (xd6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - hl.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(hl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public de0 getImageView() {
        return this.a;
    }

    public n5b getPostInfo() {
        return this.w;
    }

    public mab getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(j5b j5bVar) {
        TLRPC.User user = j5bVar.a;
        rb0 rb0Var = this.n;
        rb0Var.q(user);
        TLRPC.User user2 = j5bVar.a;
        r5b r5bVar = this.a;
        r5bVar.g(user2, rb0Var);
        r5bVar.setRoundRadius(hl.M(46.0f) >> 1);
        this.b.k(j5bVar.a.first_name);
        this.e.setText(j5bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
