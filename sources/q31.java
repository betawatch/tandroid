// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class q31 extends z21 {
    public final lf0 a;
    public final TextView b;

    public q31(Context context, ewb ewbVar) {
        super(context, ewbVar);
        lf0 lf0Var = new lf0(getContext());
        this.a = lf0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(lf0Var, b1f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        hxb.X(textView, jwb.wj, ewbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, b1f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // i31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
