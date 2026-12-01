// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
