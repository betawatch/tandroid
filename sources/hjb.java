// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class hjb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public hjb(ule uleVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        sh4.w(textView, yle.d5, uleVar, 1, 20.0f);
        addView(textView, euh.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        ane.X(textView2, yle.k5, uleVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, euh.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
