// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class aw5 extends agc {
    public final TextView c0;
    public final TextView d0;

    public aw5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = nm9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        nf4.x(textView, etb.G6, null, 1, 16.0f);
        i.addView(textView, vxe.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        cub.X(textView2, etb.z6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, vxe.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, vxe.d(-2, -2.0f, (ue6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
