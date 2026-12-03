// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class b64 extends LinearLayout {
    public final aw3 a;
    public final TextView b;
    public a64 c;

    public b64(Context context, stb stbVar) {
        super(context);
        setOrientation(0);
        aw3 aw3Var = new aw3(context, stbVar);
        this.a = aw3Var;
        aw3Var.setLines(1);
        aw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new z54(this)};
        aw3Var.setInputType(TLObject.FLAG_14);
        aw3Var.setFilters(inputFilterArr);
        aw3Var.setTextSize(1, 16.0f);
        uub.X(aw3Var, wtb.Le, stbVar);
        uub.G(aw3Var, wtb.Yc, stbVar);
        uub.C(aw3Var, wtb.lg, stbVar);
        int i = wtb.Me;
        uub.l(aw3Var, 34, i, stbVar);
        uub.D(aw3Var, i, stbVar);
        uub.l(aw3Var, 30, wtb.Ne, stbVar);
        uub.l(aw3Var, 36, wtb.mg, stbVar);
        aw3Var.setBackground(null);
        aw3Var.setHint(qf6.M0(2131753462, null));
        aw3Var.addTextChangedListener(new b7(this, (byte) 22));
        aw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.j5, stbVar);
        if (!qf6.a0) {
            addView(textView, sye.t(-2, -2, 16, 20, 0, 0, 0));
            addView(aw3Var, sye.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = sye.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(aw3Var, t);
            addView(textView, sye.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(a64 a64Var) {
        this.c = a64Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
