// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class f31 extends o21 {
    public final af0 a;
    public final TextView b;

    public f31(Context context, stb stbVar) {
        super(context, stbVar);
        af0 af0Var = new af0(getContext());
        this.a = af0Var;
        TextView textView = new TextView(getContext());
        this.b = textView;
        addView(af0Var, tye.i(30.0f, 30.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        textView.setGravity(8388611);
        textView.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        vub.X(textView, xtb.yj, stbVar);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(Typeface.SANS_SERIF);
        addView(textView, tye.i(-1.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // x21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }
}
