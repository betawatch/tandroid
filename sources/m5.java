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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m5 extends FrameLayout {
    public final kpa a;
    public final TextView b;
    public final wf0 c;
    public final ImageView d;
    public final nd0 e;
    public int f;

    public m5(Activity activity, boolean z) {
        super(activity);
        setMinimumWidth(pm.M(196.0f));
        nd0 nd0Var = new nd0((wue) null);
        this.e = nd0Var;
        nd0Var.s(pm.M(12.0f));
        wf0 wf0Var = new wf0(activity);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(18.0f));
        addView(wf0Var, g2i.d(36, 36.0f, 51, 10.0f, 10.0f, 0.0f, 0.0f));
        kpa kpaVar = new kpa(activity);
        this.a = kpaVar;
        kpaVar.setTextSize(15);
        kpaVar.setTypeface(pm.o());
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.setMaxLines(1);
        kpaVar.setGravity(19);
        if (!z) {
            addView(kpaVar, g2i.d(-1, -1.0f, 51, 61.0f, 0.0f, 52.0f, 0.0f));
            bwe.W(kpaVar, ave.y8, null);
            ImageView imageView = new ImageView(activity);
            this.d = imageView;
            imageView.setImageResource(R.drawable.account_check);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            bwe.s(imageView, ave.B9, null, PorterDuff.Mode.MULTIPLY);
            addView(imageView, g2i.d(40, -1.0f, 53, 0.0f, 0.0f, 6.0f, 0.0f));
            return;
        }
        addView(kpaVar, g2i.d(-2, -2.0f, 51, 61.0f, 7.0f, 8.0f, 0.0f));
        bwe.W(kpaVar, ave.Wg, null);
        kpaVar.l(rf6.M0(2131742794, null), false);
        TextView textView = new TextView(activity);
        this.b = textView;
        bwe.X(textView, ave.Xg, null);
        qp8.x(textView, 1, 15.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setMaxWidth(pm.M(320.0f));
        textView.setGravity(51);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, g2i.d(-2, -2.0f, 51, 61.0f, 27.0f, 8.0f, 0.0f));
    }

    public int getAccountNumber() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            bwe.W(this.a, ave.A9, null);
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
        kpa kpaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.max(M, Math.max(kpaVar.getTextPaint().measureText(kpaVar.getText().toString()), textView != null ? qp8.e(textView, textView.getPaint()) : 0.0f) + M2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
    }

    public void setObject(TLObject tLObject) {
        boolean z = tLObject instanceof s8d;
        wf0 wf0Var = this.c;
        TextView textView = this.b;
        nd0 nd0Var = this.e;
        if (z) {
            s8d s8dVar = (s8d) tLObject;
            nd0Var.p(s8dVar);
            textView.setText(uv2.m(0, s8dVar.first_name, s8dVar.last_name));
            wf0Var.g(s8dVar, nd0Var);
            return;
        }
        iqb iqbVar = (iqb) tLObject;
        nd0Var.o(iqbVar);
        textView.setText(iqbVar == null ? "" : iqbVar.title);
        wf0Var.g(iqbVar, nd0Var);
    }
}
