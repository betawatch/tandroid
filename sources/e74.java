// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e74 extends LinearLayout {
    public final nx3 a;
    public final TextView b;
    public d74 c;

    public e74(Context context, wie wieVar) {
        super(context);
        setOrientation(0);
        nx3 nx3Var = new nx3(context, wieVar);
        this.a = nx3Var;
        nx3Var.setLines(1);
        nx3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new c74(this)};
        nx3Var.setInputType(TLObject.FLAG_14);
        nx3Var.setFilters(inputFilterArr);
        nx3Var.setTextSize(1, 16.0f);
        cke.X(nx3Var, aje.Fe, wieVar);
        cke.G(nx3Var, aje.Sc, wieVar);
        cke.C(nx3Var, aje.fg, wieVar);
        int i = aje.Ge;
        cke.l(nx3Var, 34, i, wieVar);
        cke.D(nx3Var, i, wieVar);
        cke.l(nx3Var, 30, aje.He, wieVar);
        cke.l(nx3Var, 36, aje.gg, wieVar);
        nx3Var.setBackground(null);
        nx3Var.setHint(ki6.M0(2131753432, null));
        nx3Var.addTextChangedListener(new u(this, (byte) 26));
        nx3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        cke.X(textView, aje.d5, wieVar);
        if (!ki6.a0) {
            addView(textView, nqh.t(-2, -2, 16, 20, 0, 0, 0));
            addView(nx3Var, nqh.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = nqh.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(nx3Var, t);
            addView(textView, nqh.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(d74 d74Var) {
        this.c = d74Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
