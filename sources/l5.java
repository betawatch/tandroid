// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final xpa a;
    public final TextView b;
    public final de0 c;
    public final ImageView d;
    public final rb0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(hl.M(196.0f));
        rb0 rb0Var = new rb0((trb) null);
        this.e = rb0Var;
        rb0Var.s(hl.M(12.0f));
        de0 de0Var = new de0(activity);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(18.0f));
        addView(de0Var, rwe.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        xpa xpaVar = new xpa(activity);
        this.a = xpaVar;
        xpaVar.setTextSize(15);
        xpaVar.setTypeface(hl.o());
        xpaVar.setEllipsizeByGradient(true);
        xpaVar.setMaxLines(1);
        xpaVar.setGravity(19);
        if (!z) {
            addView(xpaVar, rwe.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            vsb.W(xpaVar, xrb.E8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            vsb.s(imageView, xrb.H9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, rwe.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(xpaVar, rwe.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        vsb.W(xpaVar, xrb.eh, null);
        xpaVar.l(xd6.M0(2131743030, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        vsb.X(textView, xrb.fh, null);
        tn8.w(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(hl.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, rwe.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            vsb.W(this.a, xrb.G9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = hl.M(196.0f);
        float M2 = hl.M((imageView != null ? 50 : 0) + 69);
        xpa xpaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(xpaVar.getTextPaint().measureText(xpaVar.getText().toString()), textView != null ? textView.getPaint().measureText(textView.getText().toString()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        de0 de0Var = this.c;
        TextView textView = this.b;
        rb0 rb0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            rb0Var.q(user);
            textView.setText(wv2.m(0, user.first_name, user.last_name));
            de0Var.g(user, rb0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        rb0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        de0Var.g(chat, rb0Var);
    }
}
