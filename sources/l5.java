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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final j4b a;
    public final TextView b;
    public final vg0 c;
    public final ImageView d;
    public final je0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(an.M(196.0f));
        je0 je0Var = new je0((bqd) null);
        this.e = je0Var;
        je0Var.s(an.M(12.0f));
        vg0 vg0Var = new vg0(activity);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(18.0f));
        addView(vg0Var, hyg.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        j4b j4bVar = new j4b(activity);
        this.a = j4bVar;
        j4bVar.setTextSize(15);
        j4bVar.setTypeface(an.o());
        j4bVar.setEllipsizeByGradient(true);
        j4bVar.setMaxLines(1);
        j4bVar.setGravity(19);
        if (!z) {
            addView(j4bVar, hyg.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            hrd.W(j4bVar, fqd.y8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            hrd.s(imageView, fqd.B9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, hyg.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(j4bVar, hyg.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        hrd.W(j4bVar, fqd.Wg, null);
        j4bVar.l(oo6.M0(2131742831, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        hrd.X(textView, fqd.Xg, null);
        g09.x(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(an.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, hyg.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            hrd.W(this.a, fqd.A9, null);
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
        j4b j4bVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(j4bVar.getTextPaint().measureText(j4bVar.getText().toString()), textView != null ? g09.e(textView, textView.getPaint()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        vg0 vg0Var = this.c;
        TextView textView = this.b;
        je0 je0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            je0Var.q(user);
            textView.setText(a03.m(0, user.first_name, user.last_name));
            vg0Var.g(user, je0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        je0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        vg0Var.g(chat, je0Var);
    }
}
