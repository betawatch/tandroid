// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ieb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public ieb(atb atbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        nf4.x(textView, etb.j5, atbVar, 1, 20.0f);
        addView(textView, vxe.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cub.X(textView2, etb.q5, atbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, vxe.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
