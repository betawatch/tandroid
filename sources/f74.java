// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f74 extends LinearLayout {
    public final ox3 a;
    public final TextView b;
    public e74 c;

    public f74(Context context, ule uleVar) {
        super(context);
        setOrientation(0);
        ox3 ox3Var = new ox3(context, uleVar);
        this.a = ox3Var;
        ox3Var.setLines(1);
        ox3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new d74(this)};
        ox3Var.setInputType(TLObject.FLAG_14);
        ox3Var.setFilters(inputFilterArr);
        ox3Var.setTextSize(1, 16.0f);
        ane.X(ox3Var, yle.Fe, uleVar);
        ane.G(ox3Var, yle.Sc, uleVar);
        ane.C(ox3Var, yle.fg, uleVar);
        int i = yle.Ge;
        ane.l(ox3Var, 34, i, uleVar);
        ane.D(ox3Var, i, uleVar);
        ane.l(ox3Var, 30, yle.He, uleVar);
        ane.l(ox3Var, 36, yle.gg, uleVar);
        ox3Var.setBackground(null);
        ox3Var.setHint(fj6.M0(2131753432, null));
        ox3Var.addTextChangedListener(new u(this, (byte) 26));
        ox3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        ane.X(textView, yle.d5, uleVar);
        if (!fj6.a0) {
            addView(textView, euh.t(-2, -2, 16, 20, 0, 0, 0));
            addView(ox3Var, euh.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = euh.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(ox3Var, t);
            addView(textView, euh.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(e74 e74Var) {
        this.c = e74Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
