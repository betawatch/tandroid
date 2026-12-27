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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ikb extends FrameLayout {
    public final gkb a;
    public final hkb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final je0 n;
    public final bpb r;
    public final bqd s;
    public dkb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public ikb(Context context, TLRPC.ChatFull chatFull, bqd bqdVar) {
        super(context);
        this.h = new Paint(1);
        this.n = new je0((bqd) null);
        this.r = new bpb(null, false);
        this.x = chatFull;
        this.s = bqdVar;
        gkb gkbVar = new gkb(this, context, bqdVar);
        this.a = gkbVar;
        setClipChildren(false);
        boolean z = oo6.a0;
        addView(gkbVar, hyg.d(46, 46.0f, (!z ? 8388611 : 8388613) | 16, !z ? 12.0f : 16.0f, 0.0f, !z ? 16.0f : 12.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dd9.j(context, 0);
        hkb hkbVar = new hkb(context);
        this.b = hkbVar;
        q28.i(hkbVar);
        hkbVar.setTypeface(an.o());
        hkbVar.setTextSize(16);
        hkbVar.setMaxLines(1);
        hkbVar.setTextColor(-16777216);
        hkbVar.setGravity(oo6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (oo6.a0) {
            j.addView(textView, hyg.r(-2, -2, 80));
            j.addView(hkbVar, hyg.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        } else {
            j.addView(hkbVar, hyg.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, hyg.r(-2, -2, 80));
        }
        linearLayout.addView(j, hyg.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = dd9.j(context, 0);
        if (oo6.a0) {
            j2.addView(textView3, hyg.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, hyg.r(-2, -2, 16));
            j2.addView(textView2, hyg.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        } else {
            j2.addView(textView2, hyg.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, hyg.r(-2, -2, 16));
            j2.addView(textView3, hyg.t(-2, -2, 16, 10, 0, 0, 0));
        }
        linearLayout.addView(j2, hyg.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = oo6.a0;
        addView(linearLayout, hyg.d(-1, -2.0f, 0, !z2 ? 72.0f : 18.0f, 0.0f, !z2 ? 18.0f : 72.0f, 0.0f));
        int i = fqd.d5;
        hrd.W(hkbVar, i, null);
        hrd.X(textView, i, null);
        int i2 = fqd.u6;
        hrd.X(textView2, i2, null);
        hrd.X(textView3, i2, null);
        hrd.X(textView4, i2, null);
        Drawable mutate = context.getDrawable(R.drawable.mini_stats_likes).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hrd.x(textView4, mutate, i2, null, mode);
        Drawable mutate2 = context.getDrawable(R.drawable.mini_stats_shares).mutate();
        hrd.x(textView3, mutate2, i2, null, mode);
        jr2 jr2Var = new jr2(null, mutate, 0, an.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        jr2Var.h = intrinsicWidth;
        jr2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(jr2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(an.M(2.0f));
        jr2 jr2Var2 = new jr2(null, mutate2, 0, an.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        jr2Var2.h = intrinsicWidth2;
        jr2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(jr2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(an.M(2.0f));
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = fqd.u0(fqd.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (oo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - an.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(an.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public vg0 getImageView() {
        return this.a;
    }

    public dkb getPostInfo() {
        return this.w;
    }

    public bpb getStoryAvatarParams() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(zjb zjbVar) {
        TLRPC.User user = zjbVar.a;
        je0 je0Var = this.n;
        je0Var.q(user);
        TLRPC.User user2 = zjbVar.a;
        gkb gkbVar = this.a;
        gkbVar.g(user2, je0Var);
        gkbVar.setRoundRadius(an.M(46.0f) >> 1);
        this.b.k(zjbVar.a.first_name);
        this.e.setText(zjbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
