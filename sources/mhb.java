// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class mhb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public mhb(wie wieVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        rh4.w(textView, aje.d5, wieVar, 1, 20.0f);
        addView(textView, nqh.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cke.X(textView2, aje.k5, wieVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, nqh.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
