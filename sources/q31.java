// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class q31 extends z21 {
    public final mf0 a;
    public final TextView b;

    public q31(Context context, cyb cybVar) {
        super(context, cybVar);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(mf0Var, l3f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        izb.X(textView, gyb.qj, cybVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, l3f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // i31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
