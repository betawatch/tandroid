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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final kua a;
    public final TextView b;
    public final lf0 c;
    public final ImageView d;
    public final zc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(am.M(196.0f));
        zc0 zc0Var = new zc0((ewb) null);
        this.e = zc0Var;
        zc0Var.s(am.M(12.0f));
        lf0 lf0Var = new lf0(activity);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(18.0f));
        addView(lf0Var, b1f.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        kua kuaVar = new kua(activity);
        this.a = kuaVar;
        kuaVar.setTextSize(15);
        kuaVar.setTypeface(am.o());
        kuaVar.setEllipsizeByGradient(true);
        kuaVar.setMaxLines(1);
        kuaVar.setGravity(19);
        if (!z) {
            addView(kuaVar, b1f.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            hxb.W(kuaVar, jwb.E8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            hxb.s(imageView, jwb.H9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, b1f.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(kuaVar, b1f.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        hxb.W(kuaVar, jwb.ch, null);
        kuaVar.l(jh6.M0(2131742957, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        hxb.X(textView, jwb.dh, null);
        zr8.w(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(am.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, b1f.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            hxb.W(this.a, jwb.G9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = am.M(196.0f);
        float M2 = am.M((imageView != null ? 50 : 0) + 69);
        kua kuaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(kuaVar.getTextPaint().measureText(kuaVar.getText().toString()), textView != null ? textView.getPaint().measureText(textView.getText().toString()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        lf0 lf0Var = this.c;
        TextView textView = this.b;
        zc0 zc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            zc0Var.q(user);
            textView.setText(px2.m(0, user.first_name, user.last_name));
            lf0Var.g(user, zc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        zc0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        lf0Var.g(chat, zc0Var);
    }
}
