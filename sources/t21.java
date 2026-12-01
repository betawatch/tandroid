// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class t21 extends c21 {
    public final ne0 a;
    public final TextView b;

    public t21(Context context, atb atbVar) {
        super(context, atbVar);
        ne0 ne0Var = new ne0(getContext());
        this.a = ne0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(ne0Var, vxe.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        cub.X(textView, etb.yj, atbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, vxe.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // l21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
