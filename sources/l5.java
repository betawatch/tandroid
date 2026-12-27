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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final i5b a;
    public final TextView b;
    public final vg0 c;
    public final ImageView d;
    public final je0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(an.M(196.0f));
        je0 je0Var = new je0((krd) null);
        this.e = je0Var;
        je0Var.s(an.M(12.0f));
        vg0 vg0Var = new vg0(activity);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(18.0f));
        addView(vg0Var, tzg.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        i5b i5bVar = new i5b(activity);
        this.a = i5bVar;
        i5bVar.setTextSize(15);
        i5bVar.setTypeface(an.o());
        i5bVar.setEllipsizeByGradient(true);
        i5bVar.setMaxLines(1);
        i5bVar.setGravity(19);
        if (!z) {
            addView(i5bVar, tzg.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            qsd.W(i5bVar, ord.y8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            qsd.s(imageView, ord.B9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, tzg.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(i5bVar, tzg.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        qsd.W(i5bVar, ord.Wg, null);
        i5bVar.l(qo6.M0(2131742831, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        qsd.X(textView, ord.Xg, null);
        g19.x(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(an.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, tzg.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            qsd.W(this.a, ord.A9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = an.M(196.0f);
        float M2 = an.M((imageView != null ? 50 : 0) + 69);
        i5b i5bVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(i5bVar.getTextPaint().measureText(i5bVar.getText().toString()), textView != null ? g19.e(textView, textView.getPaint()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        vg0 vg0Var = this.c;
        TextView textView = this.b;
        je0 je0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            je0Var.q(user);
            textView.setText(b03.m(0, user.first_name, user.last_name));
            vg0Var.g(user, je0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        je0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        vg0Var.g(chat, je0Var);
    }
}
