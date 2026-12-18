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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class qjb extends FrameLayout {
    public final ojb a;
    public final pjb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final ld0 n;
    public final job r;
    public final f6c s;
    public ljb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public qjb(Context context, TLRPC.ChatFull chatFull, f6c f6cVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new ld0((f6c) null);
        this.r = new job(null, false);
        this.x = chatFull;
        this.s = f6cVar;
        ojb ojbVar = new ojb(this, context, f6cVar);
        this.a = ojbVar;
        setClipChildren(false);
        boolean z = on6.a0;
        addView(ojbVar, zdf.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout k = le9.k(context, 0);
        pjb pjbVar = new pjb(context);
        this.b = pjbVar;
        v18.i(pjbVar);
        pjbVar.setTypeface(cm.o());
        pjbVar.setTextSize(16);
        pjbVar.setMaxLines(1);
        pjbVar.setTextColor(-16777216);
        pjbVar.setGravity(on6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (on6.a0) {
            k.addView(textView, zdf.r(-2, -2, 80));
            k.addView(pjbVar, zdf.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            k.addView(pjbVar, zdf.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            k.addView(textView, zdf.r(-2, -2, 80));
        }
        linearLayout.addView(k, zdf.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout k2 = le9.k(context, 0);
        if (on6.a0) {
            k2.addView(textView3, zdf.t(-2, -2, 16, 0, 0, 10, 0));
            k2.addView(textView4, zdf.r(-2, -2, 16));
            k2.addView(textView2, zdf.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            k2.addView(textView2, zdf.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            k2.addView(textView4, zdf.r(-2, -2, 16));
            k2.addView(textView3, zdf.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(k2, zdf.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = on6.a0;
        addView(linearLayout, zdf.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = j6c.d5;
        m7c.W(pjbVar, i, null);
        m7c.X(textView, i, null);
        int i2 = j6c.u6;
        m7c.X(textView2, i2, null);
        m7c.X(textView3, i2, null);
        m7c.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        m7c.x(textView3, mutate2, i2, null, mode);
        pq2 pq2Var = new pq2(null, mutate, 0, cm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        pq2Var.h = intrinsicWidth;
        pq2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(pq2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(cm.M(2.0f));
        pq2 pq2Var2 = new pq2(null, mutate2, 0, cm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        pq2Var2.h = intrinsicWidth2;
        pq2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(pq2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(cm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = j6c.u0(j6c.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (on6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - cm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(cm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public xf0 getImageView() {
        return this.a;
    }

    public ljb getPostInfo() {
        return this.w;
    }

    public job getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(hjb hjbVar) {
        TLRPC.User user = hjbVar.a;
        ld0 ld0Var = this.n;
        ld0Var.q(user);
        TLRPC.User user2 = hjbVar.a;
        ojb ojbVar = this.a;
        ojbVar.g(user2, ld0Var);
        ojbVar.setRoundRadius(cm.M(46.0f) >> 1);
        this.b.k(hjbVar.a.first_name);
        this.e.setText(hjbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
