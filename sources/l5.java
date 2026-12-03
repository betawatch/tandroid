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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final tra a;
    public final TextView b;
    public final af0 c;
    public final ImageView d;
    public final oc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(ol.M(196.0f));
        oc0 oc0Var = new oc0((rtb) null);
        this.e = oc0Var;
        oc0Var.s(ol.M(12.0f));
        af0 af0Var = new af0(activity);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(18.0f));
        addView(af0Var, sye.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        tra traVar = new tra(activity);
        this.a = traVar;
        traVar.setTextSize(15);
        traVar.setTypeface(ol.o());
        traVar.setEllipsizeByGradient(true);
        traVar.setMaxLines(1);
        traVar.setGravity(19);
        if (!z) {
            addView(traVar, sye.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            uub.W(traVar, wtb.E8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            uub.s(imageView, wtb.H9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, sye.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(traVar, sye.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        uub.W(traVar, wtb.eh, null);
        traVar.l(of6.M0(2131743024, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        uub.X(textView, wtb.fh, null);
        np8.w(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(ol.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, sye.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            uub.W(this.a, wtb.G9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = ol.M(196.0f);
        float M2 = ol.M((imageView != null ? 50 : 0) + 69);
        tra traVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(traVar.getTextPaint().measureText(traVar.getText().toString()), textView != null ? textView.getPaint().measureText(textView.getText().toString()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        af0 af0Var = this.c;
        TextView textView = this.b;
        oc0 oc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            oc0Var.q(user);
            textView.setText(ix2.m(0, user.first_name, user.last_name));
            af0Var.g(user, oc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        oc0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        af0Var.g(chat, oc0Var);
    }
}
