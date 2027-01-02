// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p34 extends LinearLayout {
    public final ou3 a;
    public final TextView b;
    public o34 c;

    public p34(Context context, ave aveVar) {
        super(context);
        setOrientation(0);
        ou3 ou3Var = new ou3(context, aveVar);
        this.a = ou3Var;
        ou3Var.setLines(1);
        ou3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new n34(this)};
        ou3Var.setInputType(TLObject.FLAG_14);
        ou3Var.setFilters(inputFilterArr);
        ou3Var.setTextSize(1, 16.0f);
        fwe.X(ou3Var, eve.Fe, aveVar);
        fwe.G(ou3Var, eve.Sc, aveVar);
        fwe.C(ou3Var, eve.fg, aveVar);
        int i = eve.Ge;
        fwe.l(ou3Var, 34, i, aveVar);
        fwe.D(ou3Var, i, aveVar);
        fwe.l(ou3Var, 30, eve.He, aveVar);
        fwe.l(ou3Var, 36, eve.gg, aveVar);
        ou3Var.setBackground(null);
        ou3Var.setHint(md6.M0(2131753432, null));
        ou3Var.addTextChangedListener(new u(this, (byte) 27));
        ou3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        fwe.X(textView, eve.d5, aveVar);
        if (!md6.a0) {
            addView(textView, f2i.t(-2, -2, 16, 20, 0, 0, 0));
            addView(ou3Var, f2i.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = f2i.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(ou3Var, t);
            addView(textView, f2i.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(o34 o34Var) {
        this.c = o34Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
