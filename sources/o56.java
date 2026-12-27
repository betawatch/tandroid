// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o56 extends xde {
    public final TextView f0;
    public final TextView g0;

    public o56(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = dd9.j(context, 1);
        TextView textView = new TextView(context);
        this.f0 = textView;
        jl4.w(textView, fqd.A6, null, 1, 16.0f);
        j.addView(textView, hyg.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        hrd.X(textView2, fqd.t6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, hyg.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, hyg.d(-2, -2.0f, (oo6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
