// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class drb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public drb(f6c f6cVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        nk4.w(textView, j6c.d5, f6cVar, 1, 20.0f);
        addView(textView, zdf.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        m7c.X(textView2, j6c.k5, f6cVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, zdf.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
