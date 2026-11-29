// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class qwc extends FrameLayout {
    public final wqb a;
    public final FrameLayout b;
    public final rc0 c;
    public final df0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final pwc h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public qwc(wqb wqbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new rc0((wqb) null);
        this.a = wqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, dve.c(-1.0f, -1));
        int i = brb.a7;
        int v0 = brb.v0(i, wqbVar);
        int v02 = brb.v0(i, wqbVar);
        int i2 = brb.i6;
        hg0 Z = brb.Z(v0, brb.v(v02, brb.v0(i2, wqbVar)), hm.L(32.0f), hm.L(32.0f));
        wrb M = asb.M(i);
        wrb p = asb.p(i, i2);
        frameLayout.setBackground(Z);
        asb.j(frameLayout, Z, M, p, wqbVar);
        s1f.b(this, 0.02f, 1.2f);
        df0 df0Var = new df0(context);
        this.d = df0Var;
        df0Var.setRoundRadius(hm.L(18.0f));
        frameLayout.addView(df0Var, dve.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        asb.X(textView, brb.G6, wqbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(hm.o());
        frameLayout.addView(textView, dve.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        pwc pwcVar = new pwc(this, context);
        this.h = pwcVar;
        frameLayout.addView(pwcVar, dve.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg2_help);
        asb.s(imageView, brb.D6, wqbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, dve.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new ch((Object) this, (Object) wqbVar, (Object) runnable, (Object) runnable2, (byte) 20));
    }

    public final void a(String str, TLRPC.User user) {
        TLRPC.User user2 = this.r;
        boolean z = (user2 == null ? 0L : user2.id) != (user != null ? user.id : 0L);
        this.r = user;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        TLRPC.User user3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        pwc pwcVar = this.h;
        df0 df0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            rc0 rc0Var = this.c;
            rc0Var.q(user4);
            df0Var.g(this.r, rc0Var);
            textView.setText(nec.r(this.r));
            if (TextUtils.isEmpty(str)) {
                pwcVar.c(null, z);
                imageView.setVisibility(8);
                return;
            } else {
                pwcVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(8);
            pwcVar.c(null, true);
            return;
        }
        setClickable(false);
        setVisibility(0);
        if (this.e == null) {
            ShapeDrawable K = brb.K(hm.L(34.0f), -1);
            this.e = K;
            asb.x(df0Var, K, brb.Fi, this.a, PorterDuff.Mode.SRC_IN);
        }
        df0Var.setImageDrawable(new go2(this.e, getContext().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
        textView.setText(nd6.M0(2131742717, null));
        pwcVar.c(str, z);
        imageView.setVisibility(8);
    }

    public float getContentBottom() {
        FrameLayout frameLayout = this.b;
        return (frameLayout.getScaleY() * (frameLayout.getHeight() - frameLayout.getPivotY())) + frameLayout.getPivotY() + frameLayout.getY();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float measuredHeight = getMeasuredHeight();
        FrameLayout frameLayout = this.b;
        int round = Math.round((measuredHeight - (frameLayout.getScaleY() * frameLayout.getMeasuredHeight())) / 2.0f);
        frameLayout.layout(0, round, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight() + round);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        int ceil = ((int) Math.ceil(r5.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
        setMeasuredDimension(View.resolveSize(Math.max(getMeasuredWidth(), ceil), i), getMeasuredHeight());
        int max = Math.max(getMeasuredWidth(), ceil);
        float measuredWidth = getMeasuredWidth() / max;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        FrameLayout frameLayout = this.b;
        frameLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        frameLayout.setScaleX(measuredWidth);
        frameLayout.setScaleY(measuredWidth);
    }
}
