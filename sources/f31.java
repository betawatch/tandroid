// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class f31 extends o21 {
    public final af0 a;
    public final TextView b;

    public f31(Context context, rtb rtbVar) {
        super(context, rtbVar);
        af0 af0Var = new af0(getContext());
        this.a = af0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(af0Var, sye.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        uub.X(textView, wtb.yj, rtbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, sye.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // x21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
