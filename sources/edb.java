// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class edb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public edb(trb trbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        se4.x(textView, xrb.j5, trbVar, 1, 20.0f);
        addView(textView, rwe.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        vsb.X(textView2, xrb.q5, trbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, rwe.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
