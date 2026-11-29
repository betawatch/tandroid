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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class t4b extends FrameLayout {
    public final r4b a;
    public final s4b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final rc0 n;
    public final n9b r;
    public final wqb s;
    public n4b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public t4b(Context context, TLRPC.ChatFull chatFull, wqb wqbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new rc0((wqb) null);
        this.r = new n9b(null, false);
        this.x = chatFull;
        this.s = wqbVar;
        r4b r4bVar = new r4b(this, context, wqbVar);
        this.a = r4bVar;
        setClipChildren(false);
        boolean z = nd6.a0;
        addView(r4bVar, dve.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = mk9.j(context, 0);
        s4b s4bVar = new s4b(context);
        this.b = s4bVar;
        op7.i(s4bVar);
        s4bVar.setTypeface(hm.o());
        s4bVar.setTextSize(16);
        s4bVar.setMaxLines(1);
        s4bVar.setTextColor(-16777216);
        s4bVar.setGravity(nd6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (nd6.a0) {
            j.addView(textView, dve.r(-2, -2, 80));
            j.addView(s4bVar, dve.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(s4bVar, dve.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, dve.r(-2, -2, 80));
        }
        linearLayout.addView(j, dve.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = mk9.j(context, 0);
        if (nd6.a0) {
            j2.addView(textView3, dve.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, dve.r(-2, -2, 16));
            j2.addView(textView2, dve.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, dve.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, dve.r(-2, -2, 16));
            j2.addView(textView3, dve.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, dve.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = nd6.a0;
        addView(linearLayout, dve.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = brb.j5;
        asb.W(s4bVar, i, null);
        asb.X(textView, i, null);
        int i2 = brb.A6;
        asb.X(textView2, i2, null);
        asb.X(textView3, i2, null);
        asb.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        asb.x(textView3, mutate2, i2, null, mode);
        go2 go2Var = new go2(null, mutate, 0, hm.L(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        go2Var.h = intrinsicWidth;
        go2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(go2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(hm.L(2.0f));
        go2 go2Var2 = new go2(null, mutate2, 0, hm.L(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        go2Var2.h = intrinsicWidth2;
        go2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(go2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(hm.L(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = brb.v0(brb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (nd6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - hm.L(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(hm.L(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public df0 getImageView() {
        return this.a;
    }

    public n4b getPostInfo() {
        return this.w;
    }

    public n9b getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(j4b j4bVar) {
        TLRPC.User user = j4bVar.a;
        rc0 rc0Var = this.n;
        rc0Var.q(user);
        TLRPC.User user2 = j4bVar.a;
        r4b r4bVar = this.a;
        r4bVar.g(user2, rc0Var);
        r4bVar.setRoundRadius(hm.L(46.0f) >> 1);
        this.b.k(j4bVar.a.first_name);
        this.e.setText(j4bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
