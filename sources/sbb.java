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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class sbb extends FrameLayout {
    public final qbb a;
    public final rbb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final ad0 n;
    public final lgb r;
    public final rxb s;
    public mbb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public sbb(Context context, TLRPC.ChatFull chatFull, rxb rxbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new ad0((rxb) null);
        this.r = new lgb(null, false);
        this.x = chatFull;
        this.s = rxbVar;
        qbb qbbVar = new qbb(this, context, rxbVar);
        this.a = qbbVar;
        setClipChildren(false);
        boolean z = fi6.a0;
        addView(qbbVar, x2f.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i = ms9.i(context, 0);
        rbb rbbVar = new rbb(context);
        this.b = rbbVar;
        ov7.i(rbbVar);
        rbbVar.setTypeface(bm.o());
        rbbVar.setTextSize(16);
        rbbVar.setMaxLines(1);
        rbbVar.setTextColor(-16777216);
        rbbVar.setGravity(fi6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (fi6.a0) {
            i.addView(textView, x2f.r(-2, -2, 80));
            i.addView(rbbVar, x2f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            i.addView(rbbVar, x2f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i.addView(textView, x2f.r(-2, -2, 80));
        }
        linearLayout.addView(i, x2f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i2 = ms9.i(context, 0);
        if (fi6.a0) {
            i2.addView(textView3, x2f.t(-2, -2, 16, 0, 0, 10, 0));
            i2.addView(textView4, x2f.r(-2, -2, 16));
            i2.addView(textView2, x2f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            i2.addView(textView2, x2f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i2.addView(textView4, x2f.r(-2, -2, 16));
            i2.addView(textView3, x2f.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(i2, x2f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = fi6.a0;
        addView(linearLayout, x2f.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i3 = vxb.d5;
        xyb.W(rbbVar, i3, null);
        xyb.X(textView, i3, null);
        int i4 = vxb.u6;
        xyb.X(textView2, i4, null);
        xyb.X(textView3, i4, null);
        xyb.X(textView4, i4, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        xyb.x(textView4, mutate, i4, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        xyb.x(textView3, mutate2, i4, null, mode);
        lp2 lp2Var = new lp2(null, mutate, 0, bm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        lp2Var.h = intrinsicWidth;
        lp2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(lp2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(bm.M(2.0f));
        lp2 lp2Var2 = new lp2(null, mutate2, 0, bm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        lp2Var2.h = intrinsicWidth2;
        lp2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(lp2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(bm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = vxb.u0(vxb.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (fi6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public mf0 getImageView() {
        return this.a;
    }

    public mbb getPostInfo() {
        return this.w;
    }

    public lgb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(ibb ibbVar) {
        TLRPC.User user = ibbVar.a;
        ad0 ad0Var = this.n;
        ad0Var.q(user);
        TLRPC.User user2 = ibbVar.a;
        qbb qbbVar = this.a;
        qbbVar.g(user2, ad0Var);
        qbbVar.setRoundRadius(bm.M(46.0f) >> 1);
        this.b.k(ibbVar.a.first_name);
        this.e.setText(ibbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
