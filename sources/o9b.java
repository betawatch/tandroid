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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class o9b extends FrameLayout {
    public final m9b a;
    public final n9b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final uc0 n;
    public final jeb r;
    public final nvb s;
    public i9b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public o9b(Context context, TLRPC.ChatFull chatFull, nvb nvbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new uc0((nvb) null);
        this.r = new jeb(null, false);
        this.x = chatFull;
        this.s = nvbVar;
        m9b m9bVar = new m9b(this, context, nvbVar);
        this.a = m9bVar;
        setClipChildren(false);
        boolean z = fg6.a0;
        addView(m9bVar, n0f.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = to9.j(context, 0);
        n9b n9bVar = new n9b(context);
        this.b = n9bVar;
        yt7.i(n9bVar);
        n9bVar.setTypeface(ul.o());
        n9bVar.setTextSize(16);
        n9bVar.setMaxLines(1);
        n9bVar.setTextColor(-16777216);
        n9bVar.setGravity(fg6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (fg6.a0) {
            j.addView(textView, n0f.r(-2, -2, 80));
            j.addView(n9bVar, n0f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(n9bVar, n0f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, n0f.r(-2, -2, 80));
        }
        linearLayout.addView(j, n0f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = to9.j(context, 0);
        if (fg6.a0) {
            j2.addView(textView3, n0f.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, n0f.r(-2, -2, 16));
            j2.addView(textView2, n0f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, n0f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, n0f.r(-2, -2, 16));
            j2.addView(textView3, n0f.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, n0f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = fg6.a0;
        addView(linearLayout, n0f.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = svb.j5;
        qwb.W(n9bVar, i, null);
        qwb.X(textView, i, null);
        int i2 = svb.A6;
        qwb.X(textView2, i2, null);
        qwb.X(textView3, i2, null);
        qwb.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        qwb.x(textView3, mutate2, i2, null, mode);
        uo2 uo2Var = new uo2(null, mutate, 0, ul.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        uo2Var.h = intrinsicWidth;
        uo2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(uo2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(ul.M(2.0f));
        uo2 uo2Var2 = new uo2(null, mutate2, 0, ul.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        uo2Var2.h = intrinsicWidth2;
        uo2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(uo2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(ul.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int w0 = svb.w0(svb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(w0);
            if (fg6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - ul.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(ul.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public gf0 getImageView() {
        return this.a;
    }

    public i9b getPostInfo() {
        return this.w;
    }

    public jeb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(e9b e9bVar) {
        TLRPC.User user = e9bVar.a;
        uc0 uc0Var = this.n;
        uc0Var.q(user);
        TLRPC.User user2 = e9bVar.a;
        m9b m9bVar = this.a;
        m9bVar.g(user2, uc0Var);
        m9bVar.setRoundRadius(ul.M(46.0f) >> 1);
        this.b.k(e9bVar.a.first_name);
        this.e.setText(e9bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
