// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class asb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public asb(bqd bqdVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        jl4.w(textView, fqd.d5, bqdVar, 1, 20.0f);
        addView(textView, hyg.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        hrd.X(textView2, fqd.k5, bqdVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, hyg.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
