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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l5 extends FrameLayout {
    public final tta a;
    public final TextView b;
    public final gf0 c;
    public final ImageView d;
    public final uc0 e;
    public int f;

    public l5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(ul.M(196.0f));
        uc0 uc0Var = new uc0((nvb) null);
        this.e = uc0Var;
        uc0Var.s(ul.M(12.0f));
        gf0 gf0Var = new gf0(activity);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(18.0f));
        addView(gf0Var, n0f.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        tta ttaVar = new tta(activity);
        this.a = ttaVar;
        ttaVar.setTextSize(15);
        ttaVar.setTypeface(ul.o());
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.setMaxLines(1);
        ttaVar.setGravity(19);
        if (!z) {
            addView(ttaVar, n0f.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            qwb.W(ttaVar, svb.E8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            qwb.s(imageView, svb.H9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, n0f.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(ttaVar, n0f.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        qwb.W(ttaVar, svb.ch, null);
        ttaVar.l(fg6.M0(2131742980, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        qwb.X(textView, svb.dh, null);
        er8.w(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(ul.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, n0f.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            qwb.W(this.a, svb.G9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = ul.M(196.0f);
        float M2 = ul.M((imageView != null ? 50 : 0) + 69);
        tta ttaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(ttaVar.getTextPaint().measureText(ttaVar.getText().toString()), textView != null ? textView.getPaint().measureText(textView.getText().toString()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.User;
        gf0 gf0Var = this.c;
        TextView textView = this.b;
        uc0 uc0Var = this.e;
        if (z) {
            TLRPC.User user = (TLRPC.User) tLObject;
            uc0Var.q(user);
            textView.setText(nx2.m(0, user.first_name, user.last_name));
            gf0Var.g(user, uc0Var);
            return;
        }
        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
        uc0Var.p(chat);
        textView.setText(chat == null ? "" : chat.title);
        gf0Var.g(chat, uc0Var);
    }
}
