// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class g31 extends p21 {
    public final bf0 a;
    public final TextView b;

    public g31(Context context, hvb hvbVar) {
        super(context, hvbVar);
        bf0 bf0Var = new bf0(getContext());
        this.a = bf0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(bf0Var, j0f.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        jwb.X(textView, lvb.yj, hvbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, j0f.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // y21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
