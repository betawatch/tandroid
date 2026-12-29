// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a06 extends q9f {
    public final TextView f0;
    public final TextView g0;

    public a06(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = y69.j(context, 1);
        TextView textView = new TextView(context);
        this.f0 = textView;
        sh4.w(textView, yle.A6, null, 1, 16.0f);
        j.addView(textView, euh.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        ane.X(textView2, yle.t6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, euh.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, euh.d(-2, -2.0f, (fj6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
