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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class n4b extends FrameLayout {
    public final l4b a;
    public final m4b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final rb0 n;
    public final f9b r;
    public final kqb s;
    public h4b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public n4b(Context context, TLRPC.ChatFull chatFull, kqb kqbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new rb0((kqb) null);
        this.r = new f9b(null, false);
        this.x = chatFull;
        this.s = kqbVar;
        l4b l4bVar = new l4b(this, context, kqbVar);
        this.a = l4bVar;
        setClipChildren(false);
        boolean z = sc6.a0;
        addView(l4bVar, que.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = ck9.j(context, 0);
        m4b m4bVar = new m4b(context);
        this.b = m4bVar;
        ep7.i(m4bVar);
        m4bVar.setTypeface(gl.o());
        m4bVar.setTextSize(16);
        m4bVar.setMaxLines(1);
        m4bVar.setTextColor(-16777216);
        m4bVar.setGravity(sc6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (sc6.a0) {
            j.addView(textView, que.r(-2, -2, 80));
            j.addView(m4bVar, que.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(m4bVar, que.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, que.r(-2, -2, 80));
        }
        linearLayout.addView(j, que.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = ck9.j(context, 0);
        if (sc6.a0) {
            j2.addView(textView3, que.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, que.r(-2, -2, 16));
            j2.addView(textView2, que.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, que.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, que.r(-2, -2, 16));
            j2.addView(textView3, que.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, que.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = sc6.a0;
        addView(linearLayout, que.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = pqb.j5;
        nrb.W(m4bVar, i, null);
        nrb.X(textView, i, null);
        int i2 = pqb.A6;
        nrb.X(textView2, i2, null);
        nrb.X(textView3, i2, null);
        nrb.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        nrb.x(textView3, mutate2, i2, null, mode);
        in2 in2Var = new in2(null, mutate, 0, gl.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        in2Var.h = intrinsicWidth;
        in2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(in2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(gl.M(2.0f));
        in2 in2Var2 = new in2(null, mutate2, 0, gl.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        in2Var2.h = intrinsicWidth2;
        in2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(in2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(gl.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = pqb.v0(pqb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (sc6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(gl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public de0 getImageView() {
        return this.a;
    }

    public h4b getPostInfo() {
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

    public void setData(d4b d4bVar) {
        TLRPC.User user = d4bVar.a;
        rb0 rb0Var = this.n;
        rb0Var.q(user);
        TLRPC.User user2 = d4bVar.a;
        l4b l4bVar = this.a;
        l4bVar.g(user2, rb0Var);
        l4bVar.setRoundRadius(gl.M(46.0f) >> 1);
        this.b.k(d4bVar.a.first_name);
        this.e.setText(d4bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
