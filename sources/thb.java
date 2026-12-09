// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class thb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public thb(iwb iwbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        bh4.w(textView, nwb.j5, iwbVar, 1, 20.0f);
        addView(textView, k1f.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        lxb.X(textView2, nwb.q5, iwbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, k1f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
