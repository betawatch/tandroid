// default package

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class f54 extends LinearLayout {
    public final fv3 a;
    public final TextView b;
    public e54 c;

    public f54(Context context, atb atbVar) {
        super(context);
        setOrientation(0);
        fv3 fv3Var = new fv3(context, atbVar);
        this.a = fv3Var;
        fv3Var.setLines(1);
        fv3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new d54(this)};
        fv3Var.setInputType(TLObject.FLAG_14);
        fv3Var.setFilters(inputFilterArr);
        fv3Var.setTextSize(1, 16.0f);
        cub.X(fv3Var, etb.Le, atbVar);
        cub.G(fv3Var, etb.Yc, atbVar);
        cub.C(fv3Var, etb.lg, atbVar);
        int i = etb.Me;
        cub.l(fv3Var, 34, i, atbVar);
        cub.D(fv3Var, i, atbVar);
        cub.l(fv3Var, 30, etb.Ne, atbVar);
        cub.l(fv3Var, 36, etb.mg, atbVar);
        fv3Var.setBackground(null);
        fv3Var.setHint(ue6.M0(2131753462, null));
        fv3Var.addTextChangedListener(new b7(this, (byte) 22));
        fv3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        cub.X(textView, etb.j5, atbVar);
        if (!ue6.a0) {
            addView(textView, vxe.t(-2, -2, 16, 20, 0, 0, 0));
            addView(fv3Var, vxe.t(-1, -2, 16, 36, 0, 20, 0));
        } else {
            LinearLayout.LayoutParams t = vxe.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(fv3Var, t);
            addView(textView, vxe.t(-2, -2, 16, 0, 0, 20, 0));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }

    public void setAfterTextChangedListener(e54 e54Var) {
        this.c = e54Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
