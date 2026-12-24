// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class n31 extends w21 {
    public final mf0 a;
    public final TextView b;

    public n31(Context context, k0c k0cVar) {
        super(context, k0cVar);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(mf0Var, o6f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        r1c.X(textView, p0c.qj, k0cVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, o6f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // f31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
