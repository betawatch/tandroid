// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ccb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public ccb(wue wueVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        of4.x(textView, ave.d5, wueVar, 1, 20.0f);
        addView(textView, g2i.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        bwe.X(textView2, ave.k5, wueVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, g2i.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
