// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ajb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public ajb(rxb rxbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.s(textView, vxb.d5, rxbVar, 1, 20.0f);
        addView(textView, x2f.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        xyb.X(textView2, vxb.k5, rxbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, x2f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
