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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final q4b a;
    public final TextView b;
    public final yg0 c;
    public final ImageView d;
    public final le0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(cn.M(196.0f));
        le0 le0Var = new le0((z6c) null);
        this.e = le0Var;
        le0Var.s(cn.M(12.0f));
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(18.0f));
        addView(yg0Var, eff.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        q4b q4bVar = new q4b(activity);
        this.a = q4bVar;
        q4bVar.setTextSize(15);
        q4bVar.setTypeface(cn.o());
        q4bVar.setEllipsizeByGradient(true);
        q4bVar.setMaxLines(1);
        q4bVar.setGravity(19);
        if (!z) {
            addView(q4bVar, eff.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            f8c.W(q4bVar, d7c.y8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            f8c.s(imageView, d7c.B9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, eff.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(q4bVar, eff.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        f8c.W(q4bVar, d7c.Wg, null);
        q4bVar.l(uo6.M0(2131742831, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        f8c.X(textView, d7c.Xg, null);
        k09.x(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(cn.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, eff.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            f8c.W(this.a, d7c.A9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = cn.M(196.0f);
        float M2 = cn.M((imageView != null ? 50 : 0) + 69);
        q4b q4bVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(q4bVar.getTextPaint().measureText(q4bVar.getText().toString()), textView != null ? k09.e(textView, textView.getPaint()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        yg0 yg0Var = this.c;
        TextView textView = this.b;
        le0 le0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            le0Var.q(user);
            textView.setText(h03.m(0, user.first_name, user.last_name));
            yg0Var.g(user, le0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        le0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        yg0Var.g(chat, le0Var);
    }
}
