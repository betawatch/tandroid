// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class kjb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public kjb(ayb aybVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.s(textView, eyb.d5, aybVar, 1, 20.0f);
        addView(textView, j3f.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        gzb.X(textView2, eyb.k5, aybVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, j3f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
