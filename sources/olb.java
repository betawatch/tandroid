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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class olb extends FrameLayout {
    public final mlb a;
    public final nlb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final le0 n;
    public final hqb r;
    public final h8c s;
    public jlb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public olb(Context context, TLRPC.ChatFull chatFull, h8c h8cVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new le0((h8c) null);
        this.r = new hqb(null, false);
        this.x = chatFull;
        this.s = h8cVar;
        mlb mlbVar = new mlb(this, context, h8cVar);
        this.a = mlbVar;
        setClipChildren(false);
        boolean z = xo6.a0;
        addView(mlbVar, mgf.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dg9.j(context, 0);
        nlb nlbVar = new nlb(context);
        this.b = nlbVar;
        j38.i(nlbVar);
        nlbVar.setTypeface(cn.o());
        nlbVar.setTextSize(16);
        nlbVar.setMaxLines(1);
        nlbVar.setTextColor(-16777216);
        nlbVar.setGravity(xo6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (xo6.a0) {
            j.addView(textView, mgf.r(-2, -2, 80));
            j.addView(nlbVar, mgf.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(nlbVar, mgf.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, mgf.r(-2, -2, 80));
        }
        linearLayout.addView(j, mgf.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = dg9.j(context, 0);
        if (xo6.a0) {
            j2.addView(textView3, mgf.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, mgf.r(-2, -2, 16));
            j2.addView(textView2, mgf.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, mgf.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, mgf.r(-2, -2, 16));
            j2.addView(textView3, mgf.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, mgf.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = xo6.a0;
        addView(linearLayout, mgf.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = l8c.d5;
        n9c.W(nlbVar, i, null);
        n9c.X(textView, i, null);
        int i2 = l8c.u6;
        n9c.X(textView2, i2, null);
        n9c.X(textView3, i2, null);
        n9c.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        n9c.x(textView3, mutate2, i2, null, mode);
        sr2 sr2Var = new sr2(null, mutate, 0, cn.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        sr2Var.h = intrinsicWidth;
        sr2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(sr2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(cn.M(2.0f));
        sr2 sr2Var2 = new sr2(null, mutate2, 0, cn.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        sr2Var2.h = intrinsicWidth2;
        sr2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(sr2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(cn.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = l8c.u0(l8c.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (xo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - cn.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(cn.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public yg0 getImageView() {
        return this.a;
    }

    public jlb getPostInfo() {
        return this.w;
    }

    public hqb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(flb flbVar) {
        TLRPC.User user = flbVar.a;
        le0 le0Var = this.n;
        le0Var.q(user);
        TLRPC.User user2 = flbVar.a;
        mlb mlbVar = this.a;
        mlbVar.g(user2, le0Var);
        mlbVar.setRoundRadius(cn.M(46.0f) >> 1);
        this.b.k(flbVar.a.first_name);
        this.e.setText(flbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
