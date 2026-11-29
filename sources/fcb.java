// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class fcb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public fcb(wqb wqbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        te4.w(textView, brb.j5, wqbVar, 1, 20.0f);
        addView(textView, dve.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        asb.X(textView2, brb.q5, wqbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, dve.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
