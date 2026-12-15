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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final wva a;
    public final TextView b;
    public final mf0 c;
    public final ImageView d;
    public final ad0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(bm.M(196.0f));
        ad0 ad0Var = new ad0((ayb) null);
        this.e = ad0Var;
        ad0Var.s(bm.M(12.0f));
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        addView(mf0Var, j3f.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        wva wvaVar = new wva(activity);
        this.a = wvaVar;
        wvaVar.setTextSize(15);
        wvaVar.setTypeface(bm.o());
        wvaVar.setEllipsizeByGradient(true);
        wvaVar.setMaxLines(1);
        wvaVar.setGravity(19);
        if (!z) {
            addView(wvaVar, j3f.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            gzb.W(wvaVar, eyb.y8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            gzb.s(imageView, eyb.B9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, j3f.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(wvaVar, j3f.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        gzb.W(wvaVar, eyb.Wg, null);
        wvaVar.l(ii6.M0(2131742940, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        gzb.X(textView, eyb.Xg, null);
        dt8.x(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(bm.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, j3f.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            gzb.W(this.a, eyb.A9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = bm.M(196.0f);
        float M2 = bm.M((imageView != null ? 50 : 0) + 69);
        wva wvaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(wvaVar.getTextPaint().measureText(wvaVar.getText().toString()), textView != null ? textView.getPaint().measureText(textView.getText().toString()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        mf0 mf0Var = this.c;
        TextView textView = this.b;
        ad0 ad0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            ad0Var.q(user);
            textView.setText(by2.m(0, user.first_name, user.last_name));
            mf0Var.g(user, ad0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        ad0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        mf0Var.g(chat, ad0Var);
    }
}
