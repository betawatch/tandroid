// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class hsb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public hsb(z6c z6cVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        pl4.w(textView, d7c.d5, z6cVar, 1, 20.0f);
        addView(textView, eff.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        f8c.X(textView2, d7c.k5, z6cVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, eff.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
