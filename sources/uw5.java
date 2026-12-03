// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uw5 extends ugc {
    public final TextView c0;
    public final TextView d0;

    public uw5(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = cn9.j(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        ig4.w(textView, wtb.G6, null, 1, 16.0f);
        j.addView(textView, sye.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        uub.X(textView2, wtb.z6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, sye.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, sye.d(-2, -2.0f, (of6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
