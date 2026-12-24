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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class bhd extends FrameLayout {
    public final h8c a;
    public final FrameLayout b;
    public final le0 c;
    public final yg0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final ahd h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public bhd(h8c h8cVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new le0((h8c) null);
        this.a = h8cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, mgf.c(-1.0f, -1));
        int i = l8c.U6;
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(i, h8cVar);
        int i2 = l8c.c6;
        l4a X = l8c.X(u0, l8c.s(u02, l8c.u0(i2, h8cVar)), cn.M(32.0f), cn.M(32.0f));
        j9c M = n9c.M(i);
        j9c p = n9c.p(i, i2);
        frameLayout.setBackground(X);
        n9c.j(frameLayout, X, M, p, h8cVar);
        anf.b(this, 0.02f, 1.2f);
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setRoundRadius(cn.M(18.0f));
        frameLayout.addView(yg0Var, mgf.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, l8c.A6, h8cVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cn.o());
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        ahd ahdVar = new ahd(this, context);
        this.h = ahdVar;
        frameLayout.addView(ahdVar, mgf.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg2_help);
        n9c.s(imageView, l8c.x6, h8cVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new xh((Object) this, (Object) h8cVar, (Object) runnable, (Object) runnable2, (byte) 21));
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
        ahd ahdVar = this.h;
        yg0 yg0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            le0 le0Var = this.c;
            le0Var.q(user4);
            yg0Var.g(this.r, le0Var);
            textView.setText(uwc.r(this.r));
            if (TextUtils.isEmpty(str)) {
                ahdVar.c(null, z);
                imageView.setVisibility(8);
                return;
            } else {
                ahdVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(8);
            ahdVar.c(null, true);
            return;
        }
        setClickable(false);
        setVisibility(0);
        if (this.e == null) {
            ShapeDrawable I = l8c.I(cn.M(34.0f), -1);
            this.e = I;
            n9c.x(yg0Var, I, l8c.xi, this.a, PorterDuff.Mode.SRC_IN);
        }
        yg0Var.setImageDrawable(new sr2(this.e, getContext().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
        textView.setText(xo6.M0(2131742538, null));
        ahdVar.c(str, z);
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
