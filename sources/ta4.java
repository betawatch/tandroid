// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ta4 extends LinearLayout {
    public final n04 a;
    public final TextView b;
    public sa4 c;

    public ta4(Context context, bqd bqdVar) {
        super(context);
        setOrientation(0);
        n04 n04Var = new n04(context, bqdVar);
        this.a = n04Var;
        n04Var.setLines(1);
        n04Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new ra4(this)};
        n04Var.setInputType(TLObject.FLAG_14);
        n04Var.setFilters(inputFilterArr);
        n04Var.setTextSize(1, 16.0f);
        hrd.X(n04Var, fqd.Fe, bqdVar);
        hrd.G(n04Var, fqd.Sc, bqdVar);
        hrd.C(n04Var, fqd.fg, bqdVar);
        int i = fqd.Ge;
        hrd.l(n04Var, 34, i, bqdVar);
        hrd.D(n04Var, i, bqdVar);
        hrd.l(n04Var, 30, fqd.He, bqdVar);
        hrd.l(n04Var, 36, fqd.gg, bqdVar);
        n04Var.setBackground(null);
        n04Var.setHint(oo6.M0(2131753432, null));
        n04Var.addTextChangedListener(new d7(this, (byte) 22));
        n04Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        hrd.X(textView, fqd.d5, bqdVar);
        if (!oo6.a0) {
            addView(textView, hyg.t(-2, -2, 16, 20, 0, 0, 0));
            addView(n04Var, hyg.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = hyg.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(n04Var, t);
            addView(textView, hyg.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(sa4 sa4Var) {
        this.c = sa4Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
