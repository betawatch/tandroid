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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ned extends FrameLayout {
    public final f6c a;
    public final FrameLayout b;
    public final ld0 c;
    public final xf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final med h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public ned(f6c f6cVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new ld0((f6c) null);
        this.a = f6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, zdf.c(-1.0f, -1));
        int i = j6c.U6;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(i, f6cVar);
        int i2 = j6c.c6;
        w2a W = j6c.W(u0, j6c.s(u02, j6c.u0(i2, f6cVar)), cm.M(32.0f), cm.M(32.0f));
        i7c M = m7c.M(i);
        i7c p = m7c.p(i, i2);
        frameLayout.setBackground(W);
        m7c.j(frameLayout, W, M, p, f6cVar);
        nkf.b(this, 0.02f, 1.2f);
        xf0 xf0Var = new xf0(context);
        this.d = xf0Var;
        xf0Var.setRoundRadius(cm.M(18.0f));
        frameLayout.addView(xf0Var, zdf.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, j6c.A6, f6cVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cm.o());
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        med medVar = new med(this, context);
        this.h = medVar;
        frameLayout.addView(medVar, zdf.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(R.drawable.msg2_help);
        m7c.s(imageView, j6c.x6, f6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new xg((Object) this, (Object) f6cVar, (Object) runnable, (Object) runnable2, (byte) 21));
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
        med medVar = this.h;
        xf0 xf0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            ld0 ld0Var = this.c;
            ld0Var.q(user4);
            xf0Var.g(this.r, ld0Var);
            textView.setText(muc.r(this.r));
            if (TextUtils.isEmpty(str)) {
                medVar.c(null, z);
                imageView.setVisibility(8);
                return;
            } else {
                medVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
        }
        if (TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(8);
            medVar.c(null, true);
            return;
        }
        setClickable(false);
        setVisibility(0);
        if (this.e == null) {
            ShapeDrawable H = j6c.H(cm.M(34.0f), -1);
            this.e = H;
            m7c.x(xf0Var, H, j6c.xi, this.a, PorterDuff.Mode.SRC_IN);
        }
        xf0Var.setImageDrawable(new pq2(this.e, getContext().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
        textView.setText(on6.M0(2131742614, null));
        medVar.c(str, z);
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
