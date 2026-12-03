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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class szc extends FrameLayout {
    public final stb a;
    public final FrameLayout b;
    public final pc0 c;
    public final bf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final rzc h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public szc(stb stbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new pc0((stb) null);
        this.a = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, sye.c(-1.0f, -1));
        int i = wtb.a7;
        int v0 = wtb.v0(i, stbVar);
        int v02 = wtb.v0(i, stbVar);
        int i2 = wtb.i6;
        fg0 Z = wtb.Z(v0, wtb.v(v02, wtb.v0(i2, stbVar)), pl.M(32.0f), pl.M(32.0f));
        qub M = uub.M(i);
        qub p = uub.p(i, i2);
        frameLayout.setBackground(Z);
        uub.j(frameLayout, Z, M, p, stbVar);
        d5f.b(this, 0.02f, 1.2f);
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.setRoundRadius(pl.M(18.0f));
        frameLayout.addView(bf0Var, sye.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, wtb.G6, stbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pl.o());
        frameLayout.addView(textView, sye.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        rzc rzcVar = new rzc(this, context);
        this.h = rzcVar;
        frameLayout.addView(rzcVar, sye.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg2_help);
        uub.s(imageView, wtb.D6, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, sye.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new kg((Object) this, (Object) stbVar, (Object) runnable, (Object) runnable2, (byte) 20));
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
        rzc rzcVar = this.h;
        bf0 bf0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            pc0 pc0Var = this.c;
            pc0Var.q(user4);
            bf0Var.g(this.r, pc0Var);
            textView.setText(mhc.r(this.r));
            if (TextUtils.isEmpty(str)) {
                rzcVar.c(null, z);
                imageView.setVisibility(8);
                return;
            } else {
                rzcVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(8);
            rzcVar.c(null, true);
            return;
        }
        setClickable(false);
        setVisibility(0);
        if (this.e == null) {
            ShapeDrawable K = wtb.K(pl.M(34.0f), -1);
            this.e = K;
            uub.x(bf0Var, K, wtb.Fi, this.a, PorterDuff.Mode.SRC_IN);
        }
        bf0Var.setImageDrawable(new qo2(this.e, getContext().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
        textView.setText(qf6.M0(2131742732, null));
        rzcVar.c(str, z);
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
