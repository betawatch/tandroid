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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class n1d extends FrameLayout {
    public final nvb a;
    public final FrameLayout b;
    public final uc0 c;
    public final gf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final m1d h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public n1d(nvb nvbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new uc0((nvb) null);
        this.a = nvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, n0f.c(-1.0f, -1));
        int i = svb.a7;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(i, nvbVar);
        int i2 = svb.i6;
        kg0 Z = svb.Z(w0, svb.v(w02, svb.w0(i2, nvbVar)), ul.M(32.0f), ul.M(32.0f));
        mwb M = qwb.M(i);
        mwb p = qwb.p(i, i2);
        frameLayout.setBackground(Z);
        qwb.j(frameLayout, Z, M, p, nvbVar);
        b7f.b(this, 0.02f, 1.2f);
        gf0 gf0Var = new gf0(context);
        this.d = gf0Var;
        gf0Var.setRoundRadius(ul.M(18.0f));
        frameLayout.addView(gf0Var, n0f.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        qwb.X(textView, svb.G6, nvbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ul.o());
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        m1d m1dVar = new m1d(this, context);
        this.h = m1dVar;
        frameLayout.addView(m1dVar, n0f.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg2_help);
        qwb.s(imageView, svb.D6, nvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new qg((Object) this, (Object) nvbVar, (Object) runnable, (Object) runnable2, (byte) 21));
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
        m1d m1dVar = this.h;
        gf0 gf0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            uc0 uc0Var = this.c;
            uc0Var.q(user4);
            gf0Var.g(this.r, uc0Var);
            textView.setText(ijc.r(this.r));
            if (TextUtils.isEmpty(str)) {
                m1dVar.c(null, z);
                imageView.setVisibility(8);
                return;
            } else {
                m1dVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(8);
            m1dVar.c(null, true);
            return;
        }
        setClickable(false);
        setVisibility(0);
        if (this.e == null) {
            ShapeDrawable K = svb.K(ul.M(34.0f), -1);
            this.e = K;
            qwb.x(gf0Var, K, svb.Di, this.a, PorterDuff.Mode.SRC_IN);
        }
        gf0Var.setImageDrawable(new uo2(this.e, getContext().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
        textView.setText(fg6.M0(2131742691, null));
        m1dVar.c(str, z);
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
