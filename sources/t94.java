// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t94 extends LinearLayout {
    public final lz3 a;
    public final TextView b;
    public s94 c;

    public t94(Context context, f6c f6cVar) {
        super(context);
        setOrientation(0);
        lz3 lz3Var = new lz3(context, f6cVar);
        this.a = lz3Var;
        lz3Var.setLines(1);
        lz3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new r94(this)};
        lz3Var.setInputType(TLObject.FLAG_14);
        lz3Var.setFilters(inputFilterArr);
        lz3Var.setTextSize(1, 16.0f);
        m7c.X(lz3Var, j6c.Fe, f6cVar);
        m7c.G(lz3Var, j6c.Sc, f6cVar);
        m7c.C(lz3Var, j6c.fg, f6cVar);
        int i = j6c.Ge;
        m7c.l(lz3Var, 34, i, f6cVar);
        m7c.D(lz3Var, i, f6cVar);
        m7c.l(lz3Var, 30, j6c.He, f6cVar);
        m7c.l(lz3Var, 36, j6c.gg, f6cVar);
        lz3Var.setBackground(null);
        lz3Var.setHint(on6.M0(2131753464, null));
        lz3Var.addTextChangedListener(new d7(this, (byte) 21));
        lz3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.d5, f6cVar);
        if (!on6.a0) {
            addView(textView, zdf.t(-2, -2, 16, 20, 0, 0, 0));
            addView(lz3Var, zdf.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = zdf.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(lz3Var, t);
            addView(textView, zdf.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(s94 s94Var) {
        this.c = s94Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
