// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class bfb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public bfb(stb stbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zt2.t(textView, wtb.j5, stbVar, 1, 20.0f);
        addView(textView, sye.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        uub.X(textView2, wtb.q5, stbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, sye.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
