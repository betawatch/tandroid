// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jz5 extends alc {
    public final TextView c0;
    public final TextView d0;

    public jz5(Context context) {
        super(context, 6, 0, true);
        LinearLayout i = ps9.i(context, 1);
        TextView textView = new TextView(context);
        this.c0 = textView;
        zu2.s(textView, cyb.A6, null, 1, 16.0f);
        i.addView(textView, h3f.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.d0 = textView2;
        ezb.X(textView2, cyb.t6, null);
        textView2.setTextSize(1, 13.0f);
        i.addView(textView2, h3f.t(-2, -2, 5, 0, 1, 0, 0));
        addView(i, h3f.d(-2, -2.0f, (hi6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
