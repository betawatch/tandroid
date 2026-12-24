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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class sdb extends FrameLayout {
    public final qdb a;
    public final rdb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final ad0 n;
    public final lib r;
    public final k0c s;
    public mdb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public sdb(Context context, TLRPC.ChatFull chatFull, k0c k0cVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new ad0((k0c) null);
        this.r = new lib(null, false);
        this.x = chatFull;
        this.s = k0cVar;
        qdb qdbVar = new qdb(this, context, k0cVar);
        this.a = qdbVar;
        setClipChildren(false);
        boolean z = wi6.a0;
        addView(qdbVar, n6f.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i = nu9.i(context, 0);
        rdb rdbVar = new rdb(context);
        this.b = rdbVar;
        xw7.i(rdbVar);
        rdbVar.setTypeface(bm.o());
        rdbVar.setTextSize(16);
        rdbVar.setMaxLines(1);
        rdbVar.setTextColor(-16777216);
        rdbVar.setGravity(wi6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (wi6.a0) {
            i.addView(textView, n6f.r(-2, -2, 80));
            i.addView(rdbVar, n6f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            i.addView(rdbVar, n6f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i.addView(textView, n6f.r(-2, -2, 80));
        }
        linearLayout.addView(i, n6f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i2 = nu9.i(context, 0);
        if (wi6.a0) {
            i2.addView(textView3, n6f.t(-2, -2, 16, 0, 0, 10, 0));
            i2.addView(textView4, n6f.r(-2, -2, 16));
            i2.addView(textView2, n6f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            i2.addView(textView2, n6f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i2.addView(textView4, n6f.r(-2, -2, 16));
            i2.addView(textView3, n6f.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(i2, n6f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = wi6.a0;
        addView(linearLayout, n6f.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i3 = p0c.d5;
        r1c.W(rdbVar, i3, null);
        r1c.X(textView, i3, null);
        int i4 = p0c.u6;
        r1c.X(textView2, i4, null);
        r1c.X(textView3, i4, null);
        r1c.X(textView4, i4, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.x(textView4, mutate, i4, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        r1c.x(textView3, mutate2, i4, null, mode);
        jp2 jp2Var = new jp2(null, mutate, 0, bm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        jp2Var.h = intrinsicWidth;
        jp2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(jp2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(bm.M(2.0f));
        jp2 jp2Var2 = new jp2(null, mutate2, 0, bm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        jp2Var2.h = intrinsicWidth2;
        jp2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(jp2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(bm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = p0c.u0(p0c.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (wi6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public mf0 getImageView() {
        return this.a;
    }

    public mdb getPostInfo() {
        return this.w;
    }

    public lib getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(idb idbVar) {
        TLRPC.User user = idbVar.a;
        ad0 ad0Var = this.n;
        ad0Var.q(user);
        TLRPC.User user2 = idbVar.a;
        qdb qdbVar = this.a;
        qdbVar.g(user2, ad0Var);
        qdbVar.setRoundRadius(bm.M(46.0f) >> 1);
        this.b.k(idbVar.a.first_name);
        this.e.setText(idbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
