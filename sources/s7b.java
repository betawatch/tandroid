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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class s7b extends FrameLayout {
    public final q7b a;
    public final r7b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final pc0 n;
    public final lcb r;
    public final stb s;
    public m7b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public s7b(Context context, TLRPC.ChatFull chatFull, stb stbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new pc0((stb) null);
        this.r = new lcb(null, false);
        this.x = chatFull;
        this.s = stbVar;
        q7b q7bVar = new q7b(this, context, stbVar);
        this.a = q7bVar;
        setClipChildren(false);
        boolean z = qf6.a0;
        addView(q7bVar, sye.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i = ep9.i(context, 0);
        r7b r7bVar = new r7b(context);
        this.b = r7bVar;
        es7.i(r7bVar);
        r7bVar.setTypeface(pl.o());
        r7bVar.setTextSize(16);
        r7bVar.setMaxLines(1);
        r7bVar.setTextColor(-16777216);
        r7bVar.setGravity(qf6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (qf6.a0) {
            i.addView(textView, sye.r(-2, -2, 80));
            i.addView(r7bVar, sye.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            i.addView(r7bVar, sye.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i.addView(textView, sye.r(-2, -2, 80));
        }
        linearLayout.addView(i, sye.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i2 = ep9.i(context, 0);
        if (qf6.a0) {
            i2.addView(textView3, sye.t(-2, -2, 16, 0, 0, 10, 0));
            i2.addView(textView4, sye.r(-2, -2, 16));
            i2.addView(textView2, sye.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            i2.addView(textView2, sye.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i2.addView(textView4, sye.r(-2, -2, 16));
            i2.addView(textView3, sye.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(i2, sye.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = qf6.a0;
        addView(linearLayout, sye.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i3 = wtb.j5;
        uub.W(r7bVar, i3, null);
        uub.X(textView, i3, null);
        int i4 = wtb.A6;
        uub.X(textView2, i4, null);
        uub.X(textView3, i4, null);
        uub.X(textView4, i4, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.x(textView4, mutate, i4, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        uub.x(textView3, mutate2, i4, null, mode);
        qo2 qo2Var = new qo2(null, mutate, 0, pl.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        qo2Var.h = intrinsicWidth;
        qo2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(qo2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(pl.M(2.0f));
        qo2 qo2Var2 = new qo2(null, mutate2, 0, pl.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        qo2Var2.h = intrinsicWidth2;
        qo2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(qo2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(pl.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = wtb.v0(wtb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (qf6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pl.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(pl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public bf0 getImageView() {
        return this.a;
    }

    public m7b getPostInfo() {
        return this.w;
    }

    public lcb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(i7b i7bVar) {
        TLRPC.User user = i7bVar.a;
        pc0 pc0Var = this.n;
        pc0Var.q(user);
        TLRPC.User user2 = i7bVar.a;
        q7b q7bVar = this.a;
        q7bVar.g(user2, pc0Var);
        q7bVar.setRoundRadius(pl.M(46.0f) >> 1);
        this.b.k(i7bVar.a.first_name);
        this.e.setText(i7bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
