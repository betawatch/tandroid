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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final dra a;
    public final TextView b;
    public final ne0 c;
    public final ImageView d;
    public final bc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(gl.M(196.0f));
        bc0 bc0Var = new bc0((ysb) null);
        this.e = bc0Var;
        bc0Var.s(gl.M(12.0f));
        ne0 ne0Var = new ne0(activity);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(18.0f));
        addView(ne0Var, uxe.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        dra draVar = new dra(activity);
        this.a = draVar;
        draVar.setTextSize(15);
        draVar.setTypeface(gl.o());
        draVar.setEllipsizeByGradient(true);
        draVar.setMaxLines(1);
        draVar.setGravity(19);
        if (!z) {
            addView(draVar, uxe.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            aub.W(draVar, ctb.E8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            aub.s(imageView, ctb.H9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, uxe.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(draVar, uxe.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        aub.W(draVar, ctb.eh, null);
        draVar.l(ve6.M0(2131743030, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        aub.X(textView, ctb.fh, null);
        yo8.w(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(gl.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, uxe.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            aub.W(this.a, ctb.G9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = gl.M(196.0f);
        float M2 = gl.M((imageView != null ? 50 : 0) + 69);
        dra draVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(draVar.getTextPaint().measureText(draVar.getText().toString()), textView != null ? textView.getPaint().measureText(textView.getText().toString()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        ne0 ne0Var = this.c;
        TextView textView = this.b;
        bc0 bc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            bc0Var.q(user);
            textView.setText(pw2.m(0, user.first_name, user.last_name));
            ne0Var.g(user, bc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        bc0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        ne0Var.g(chat, bc0Var);
    }
}
