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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k5 extends FrameLayout {
    public final bwa a;
    public final TextView b;
    public final cg0 c;
    public final ImageView d;
    public final sd0 e;
    public int f;

    public k5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(nm.M(196.0f));
        sd0 sd0Var = new sd0((ule) null);
        this.e = sd0Var;
        sd0Var.s(nm.M(12.0f));
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(18.0f));
        addView(cg0Var, euh.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        bwa bwaVar = new bwa(activity);
        this.a = bwaVar;
        bwaVar.setTextSize(15);
        bwaVar.setTypeface(nm.o());
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.setMaxLines(1);
        bwaVar.setGravity(19);
        if (!z) {
            addView(bwaVar, euh.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            ane.W(bwaVar, yle.y8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            ane.s(imageView, yle.B9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, euh.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(bwaVar, euh.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        ane.W(bwaVar, yle.Wg, null);
        bwaVar.l(fj6.M0(2131742796, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        ane.X(textView, yle.Xg, null);
        nu8.x(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(nm.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, euh.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            ane.W(this.a, yle.A9, null);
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
        bwa bwaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(bwaVar.getTextPaint().measureText(bwaVar.getText().toString()), textView != null ? nu8.e(textView, textView.getPaint()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof k2d;
        cg0 cg0Var = this.c;
        TextView textView = this.b;
        sd0 sd0Var = this.e;
        if (z) {
            k2d k2dVar = (k2d) tLObject;
            sd0Var.p(k2dVar);
            textView.setText(jx2.m(0, k2dVar.first_name, k2dVar.last_name));
            cg0Var.g(k2dVar, sd0Var);
            return;
        }
        bxb bxbVar = (bxb) tLObject;
        sd0Var.o(bxbVar);
        textView.setText(bxbVar == null ? "" : bxbVar.title);
        cg0Var.g(bxbVar, sd0Var);
    }
}
