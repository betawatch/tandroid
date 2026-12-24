// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gtb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public gtb(h8c h8cVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        rl4.w(textView, l8c.d5, h8cVar, 1, 20.0f);
        addView(textView, mgf.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        n9c.X(textView2, l8c.k5, h8cVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, mgf.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
