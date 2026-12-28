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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k5 extends FrameLayout {
    public final hua a;
    public final TextView b;
    public final cg0 c;
    public final ImageView d;
    public final sd0 e;
    public int f;

    public k5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(nm.M(196.0f));
        sd0 sd0Var = new sd0((wie) null);
        this.e = sd0Var;
        sd0Var.s(nm.M(12.0f));
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(18.0f));
        addView(cg0Var, nqh.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        hua huaVar = new hua(activity);
        this.a = huaVar;
        huaVar.setTextSize(15);
        huaVar.setTypeface(nm.o());
        huaVar.setEllipsizeByGradient(true);
        huaVar.setMaxLines(1);
        huaVar.setGravity(19);
        if (!z) {
            addView(huaVar, nqh.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            cke.W(huaVar, aje.y8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            cke.s(imageView, aje.B9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, nqh.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(huaVar, nqh.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        cke.W(huaVar, aje.Wg, null);
        huaVar.l(ki6.M0(2131742831, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        cke.X(textView, aje.Xg, null);
        vs8.x(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(nm.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, nqh.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            cke.W(this.a, aje.A9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = nm.M(196.0f);
        float M2 = nm.M((imageView != null ? 50 : 0) + 69);
        hua huaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(huaVar.getTextPaint().measureText(huaVar.getText().toString()), textView != null ? vs8.e(textView, textView.getPaint()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof qzc;
        cg0 cg0Var = this.c;
        TextView textView = this.b;
        sd0 sd0Var = this.e;
        if (z) {
            qzc qzcVar = (qzc) tLObject;
            sd0Var.p(qzcVar);
            textView.setText(hx2.m(0, qzcVar.first_name, qzcVar.last_name));
            cg0Var.g(qzcVar, sd0Var);
            return;
        }
        tub tubVar = (tub) tLObject;
        sd0Var.o(tubVar);
        textView.setText(tubVar == null ? "" : tubVar.title);
        cg0Var.g(tubVar, sd0Var);
    }
}
