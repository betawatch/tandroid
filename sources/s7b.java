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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class s7b extends FrameLayout {
    public final q7b a;
    public final r7b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final oc0 n;
    public final kcb r;
    public final stb s;
    public m7b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public s7b(Context context, TLRPC.ChatFull chatFull, stb stbVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new oc0((stb) null);
        this.r = new kcb(null, false);
        this.x = chatFull;
        this.s = stbVar;
        q7b q7bVar = new q7b(this, context, stbVar);
        this.a = q7bVar;
        setClipChildren(false);
        boolean z = pf6.a0;
        addView(q7bVar, tye.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dn9.j(context, 0);
        r7b r7bVar = new r7b(context);
        this.b = r7bVar;
        es7.i(r7bVar);
        r7bVar.setTypeface(ol.o());
        r7bVar.setTextSize(16);
        r7bVar.setMaxLines(1);
        r7bVar.setTextColor(-16777216);
        r7bVar.setGravity(pf6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (pf6.a0) {
            j.addView(textView, tye.r(-2, -2, 80));
            j.addView(r7bVar, tye.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(r7bVar, tye.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, tye.r(-2, -2, 80));
        }
        linearLayout.addView(j, tye.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = dn9.j(context, 0);
        if (pf6.a0) {
            j2.addView(textView3, tye.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, tye.r(-2, -2, 16));
            j2.addView(textView2, tye.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, tye.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, tye.r(-2, -2, 16));
            j2.addView(textView3, tye.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, tye.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = pf6.a0;
        addView(linearLayout, tye.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = xtb.j5;
        vub.W(r7bVar, i, null);
        vub.X(textView, i, null);
        int i2 = xtb.A6;
        vub.X(textView2, i2, null);
        vub.X(textView3, i2, null);
        vub.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vub.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        vub.x(textView3, mutate2, i2, null, mode);
        po2 po2Var = new po2(null, mutate, 0, ol.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        po2Var.h = intrinsicWidth;
        po2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(po2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(ol.M(2.0f));
        po2 po2Var2 = new po2(null, mutate2, 0, ol.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        po2Var2.h = intrinsicWidth2;
        po2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(po2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(ol.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = xtb.v0(xtb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (pf6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - ol.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(ol.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public af0 getImageView() {
        return this.a;
    }

    public m7b getPostInfo() {
        return this.w;
    }

    public kcb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(i7b i7bVar) {
        TLRPC.User user = i7bVar.a;
        oc0 oc0Var = this.n;
        oc0Var.q(user);
        TLRPC.User user2 = i7bVar.a;
        q7b q7bVar = this.a;
        q7bVar.g(user2, oc0Var);
        q7bVar.setRoundRadius(ol.M(46.0f) >> 1);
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
