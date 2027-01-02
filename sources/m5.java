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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m5 extends FrameLayout {
    public final nka a;
    public final TextView b;
    public final vf0 c;
    public final ImageView d;
    public final md0 e;
    public int f;

    public m5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(pm.M(196.0f));
        md0 md0Var = new md0((ave) null);
        this.e = md0Var;
        md0Var.s(pm.M(12.0f));
        vf0 vf0Var = new vf0(activity);
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(18.0f));
        addView(vf0Var, f2i.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        nka nkaVar = new nka(activity);
        this.a = nkaVar;
        nkaVar.setTextSize(15);
        nkaVar.setTypeface(pm.o());
        nkaVar.setEllipsizeByGradient(true);
        nkaVar.setMaxLines(1);
        nkaVar.setGravity(19);
        if (!z) {
            addView(nkaVar, f2i.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            fwe.W(nkaVar, eve.y8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            fwe.s(imageView, eve.B9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, f2i.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(nkaVar, f2i.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        fwe.W(nkaVar, eve.Wg, null);
        nkaVar.l(md6.M0(2131742732, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        fwe.X(textView, eve.Xg, null);
        qm8.x(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(pm.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, f2i.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            fwe.W(this.a, eve.A9, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        ImageView imageView = this.d;
        if (imageView != null || ((textView = this.b) != null && getLayoutParams().width != -2)) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
            return;
        }
        float M = pm.M(196.0f);
        float M2 = pm.M((imageView != null ? 50 : 0) + 69);
        nka nkaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(nkaVar.getTextPaint().measureText(nkaVar.getText().toString()), textView != null ? qm8.e(textView, textView.getPaint()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof w8d;
        vf0 vf0Var = this.c;
        TextView textView = this.b;
        md0 md0Var = this.e;
        if (z) {
            w8d w8dVar = (w8d) tLObject;
            md0Var.p(w8dVar);
            textView.setText(wu2.m(0, w8dVar.first_name, w8dVar.last_name));
            vf0Var.h(w8dVar, md0Var);
            return;
        }
        jlb jlbVar = (jlb) tLObject;
        md0Var.o(jlbVar);
        textView.setText(jlbVar == null ? "" : jlbVar.title);
        vf0Var.h(jlbVar, md0Var);
    }
}
