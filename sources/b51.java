// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class b51 extends k41 {
    public final vg0 a;
    public final TextView b;

    public b51(Context context, bqd bqdVar) {
        super(context, bqdVar);
        vg0 vg0Var = new vg0(getContext());
        this.a = vg0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(vg0Var, hyg.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        hrd.X(textView, fqd.qj, bqdVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, hyg.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // t41
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
