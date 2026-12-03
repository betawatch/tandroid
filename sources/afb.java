// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class afb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public afb(rtb rtbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        ig4.w(textView, wtb.j5, rtbVar, 1, 20.0f);
        addView(textView, sye.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        uub.X(textView2, wtb.q5, rtbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, sye.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
