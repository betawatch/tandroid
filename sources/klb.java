// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class klb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public klb(k0c k0cVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        xu2.s(textView, p0c.d5, k0cVar, 1, 20.0f);
        addView(textView, o6f.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        r1c.X(textView2, p0c.k5, k0cVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, o6f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
