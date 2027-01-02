// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class i31 extends t21 {
    public final vf0 a;
    public final TextView b;

    public i31(Context context, ave aveVar) {
        super(context, aveVar);
        vf0 vf0Var = new vf0(getContext());
        this.a = vf0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(vf0Var, f2i.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        fwe.X(textView, eve.qj, aveVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, f2i.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // c31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
