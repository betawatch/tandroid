// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class h31 extends q21 {
    public final df0 a;
    public final TextView b;

    public h31(Context context, wqb wqbVar) {
        super(context, wqbVar);
        df0 df0Var = new df0(getContext());
        this.a = df0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(df0Var, dve.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        asb.X(textView, brb.yj, wqbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, dve.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // z21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
