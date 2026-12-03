// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a64 extends LinearLayout {
    public final zv3 a;
    public final TextView b;
    public z54 c;

    public a64(Context context, rtb rtbVar) {
        super(context);
        setOrientation(0);
        zv3 zv3Var = new zv3(context, rtbVar);
        this.a = zv3Var;
        zv3Var.setLines(1);
        zv3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new y54(this)};
        zv3Var.setInputType(TLObject.FLAG_14);
        zv3Var.setFilters(inputFilterArr);
        zv3Var.setTextSize(1, 16.0f);
        uub.X(zv3Var, wtb.Le, rtbVar);
        uub.G(zv3Var, wtb.Yc, rtbVar);
        uub.C(zv3Var, wtb.lg, rtbVar);
        int i = wtb.Me;
        uub.l(zv3Var, 34, i, rtbVar);
        uub.D(zv3Var, i, rtbVar);
        uub.l(zv3Var, 30, wtb.Ne, rtbVar);
        uub.l(zv3Var, 36, wtb.mg, rtbVar);
        zv3Var.setBackground(null);
        zv3Var.setHint(of6.M0(2131753462, null));
        zv3Var.addTextChangedListener(new b7(this, (byte) 22));
        zv3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.j5, rtbVar);
        if (!of6.a0) {
            addView(textView, sye.t(-2, -2, 16, 20, 0, 0, 0));
            addView(zv3Var, sye.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = sye.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(zv3Var, t);
            addView(textView, sye.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(z54 z54Var) {
        this.c = z54Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
