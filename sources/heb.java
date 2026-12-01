// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class heb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public heb(ysb ysbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        of4.x(textView, ctb.j5, ysbVar, 1, 20.0f);
        addView(textView, uxe.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        aub.X(textView2, ctb.q5, ysbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, uxe.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
