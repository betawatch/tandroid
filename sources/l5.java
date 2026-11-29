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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final yoa a;
    public final TextView b;
    public final df0 c;
    public final ImageView d;
    public final rc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(hm.L(196.0f));
        rc0 rc0Var = new rc0((wqb) null);
        this.e = rc0Var;
        rc0Var.s(hm.L(12.0f));
        df0 df0Var = new df0(activity);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(18.0f));
        addView(df0Var, dve.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        yoa yoaVar = new yoa(activity);
        this.a = yoaVar;
        yoaVar.setTextSize(15);
        yoaVar.setTypeface(hm.o());
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.setMaxLines(1);
        yoaVar.setGravity(19);
        if (!z) {
            addView(yoaVar, dve.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            asb.W(yoaVar, brb.E8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            asb.s(imageView, brb.H9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, dve.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(yoaVar, dve.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        asb.W(yoaVar, brb.eh, null);
        yoaVar.l(nd6.M0(2131743006, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        asb.X(textView, brb.fh, null);
        um8.w(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(hm.L(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, dve.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            asb.W(this.a, brb.G9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), TLObject.FLAG_30));
            return;
        }
        float L = hm.L(196.0f);
        float L2 = hm.L((imageView != null ? 50 : 0) + 69);
        yoa yoaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(L, Math.max(yoaVar.getTextPaint().measureText(yoaVar.getText().toString()), textView != null ? textView.getPaint().measureText(textView.getText().toString()) : 0.0f) + L2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        df0 df0Var = this.c;
        TextView textView = this.b;
        rc0 rc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            rc0Var.q(user);
            textView.setText(rw2.m(0, user.first_name, user.last_name));
            df0Var.g(user, rc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        rc0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        df0Var.g(chat, rc0Var);
    }
}
