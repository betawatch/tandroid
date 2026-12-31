// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h54 extends LinearLayout {
    public final xv3 a;
    public final TextView b;
    public g54 c;

    public h54(Context context, wue wueVar) {
        super(context);
        setOrientation(0);
        xv3 xv3Var = new xv3(context, wueVar);
        this.a = xv3Var;
        xv3Var.setLines(1);
        xv3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new f54(this)};
        xv3Var.setInputType(TLObject.FLAG_14);
        xv3Var.setFilters(inputFilterArr);
        xv3Var.setTextSize(1, 16.0f);
        bwe.X(xv3Var, ave.Fe, wueVar);
        bwe.G(xv3Var, ave.Sc, wueVar);
        bwe.C(xv3Var, ave.fg, wueVar);
        int i = ave.Ge;
        bwe.l(xv3Var, 34, i, wueVar);
        bwe.D(xv3Var, i, wueVar);
        bwe.l(xv3Var, 30, ave.He, wueVar);
        bwe.l(xv3Var, 36, ave.gg, wueVar);
        xv3Var.setBackground(null);
        xv3Var.setHint(rf6.M0(2131753432, null));
        xv3Var.addTextChangedListener(new u(this, (byte) 27));
        xv3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        bwe.X(textView, ave.d5, wueVar);
        if (!rf6.a0) {
            addView(textView, g2i.t(-2, -2, 16, 20, 0, 0, 0));
            addView(xv3Var, g2i.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = g2i.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(xv3Var, t);
            addView(textView, g2i.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(g54 g54Var) {
        this.c = g54Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
