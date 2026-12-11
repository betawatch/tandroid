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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class fab extends FrameLayout {
    public final dab a;
    public final eab b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final zc0 n;
    public final zeb r;
    public final ewb s;
    public z9b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public fab(Context context, TLRPC.ChatFull chatFull, ewb ewbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new zc0((ewb) null);
        this.r = new zeb(null, false);
        this.x = chatFull;
        this.s = ewbVar;
        dab dabVar = new dab(this, context, ewbVar);
        this.a = dabVar;
        setClipChildren(false);
        boolean z = jh6.a0;
        addView(dabVar, b1f.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = gp9.j(context, 0);
        eab eabVar = new eab(context);
        this.b = eabVar;
        ru7.i(eabVar);
        eabVar.setTypeface(am.o());
        eabVar.setTextSize(16);
        eabVar.setMaxLines(1);
        eabVar.setTextColor(-16777216);
        eabVar.setGravity(jh6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (jh6.a0) {
            j.addView(textView, b1f.r(-2, -2, 80));
            j.addView(eabVar, b1f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(eabVar, b1f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, b1f.r(-2, -2, 80));
        }
        linearLayout.addView(j, b1f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = gp9.j(context, 0);
        if (jh6.a0) {
            j2.addView(textView3, b1f.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, b1f.r(-2, -2, 16));
            j2.addView(textView2, b1f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, b1f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, b1f.r(-2, -2, 16));
            j2.addView(textView3, b1f.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, b1f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = jh6.a0;
        addView(linearLayout, b1f.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = jwb.j5;
        hxb.W(eabVar, i, null);
        hxb.X(textView, i, null);
        int i2 = jwb.A6;
        hxb.X(textView2, i2, null);
        hxb.X(textView3, i2, null);
        hxb.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        hxb.x(textView3, mutate2, i2, null, mode);
        zo2 zo2Var = new zo2(null, mutate, 0, am.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        zo2Var.h = intrinsicWidth;
        zo2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(zo2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(am.M(2.0f));
        zo2 zo2Var2 = new zo2(null, mutate2, 0, am.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        zo2Var2.h = intrinsicWidth2;
        zo2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(zo2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(am.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int w0 = jwb.w0(jwb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(w0);
            if (jh6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - am.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(am.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public lf0 getImageView() {
        return this.a;
    }

    public z9b getPostInfo() {
        return this.w;
    }

    public zeb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(v9b v9bVar) {
        TLRPC.User user = v9bVar.a;
        zc0 zc0Var = this.n;
        zc0Var.q(user);
        TLRPC.User user2 = v9bVar.a;
        dab dabVar = this.a;
        dabVar.g(user2, zc0Var);
        dabVar.setRoundRadius(am.M(46.0f) >> 1);
        this.b.k(v9bVar.a.first_name);
        this.e.setText(v9bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
