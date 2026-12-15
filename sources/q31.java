// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class q31 extends z21 {
    public final mf0 a;
    public final TextView b;

    public q31(Context context, ayb aybVar) {
        super(context, aybVar);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(mf0Var, j3f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        gzb.X(textView, eyb.qj, aybVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, j3f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // i31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
