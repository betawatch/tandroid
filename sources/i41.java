// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class i41 extends r31 {
    public final xf0 a;
    public final TextView b;

    public i41(Context context, f6c f6cVar) {
        super(context, f6cVar);
        xf0 xf0Var = new xf0(getContext());
        this.a = xf0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(xf0Var, zdf.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        m7c.X(textView, j6c.qj, f6cVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, zdf.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // a41
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
