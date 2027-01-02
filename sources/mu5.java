// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mu5 extends vhf {
    public final TextView f0;
    public final TextView g0;

    public mu5(Context context) {
        super(context, 6, 0, true);
        LinearLayout j = s98.j(context, 1);
        TextView textView = new TextView(context);
        this.f0 = textView;
        vd4.x(textView, eve.A6, null, 1, 16.0f);
        j.addView(textView, f2i.r(-2, -2, 5));
        TextView textView2 = new TextView(context);
        this.g0 = textView2;
        fwe.X(textView2, eve.t6, null);
        textView2.setTextSize(1, 13.0f);
        j.addView(textView2, f2i.t(-2, -2, 5, 0, 1, 0, 0));
        addView(j, f2i.d(-2, -2.0f, (md6.a0 ? 3 : 5) | 16, 18.0f, 0.0f, 18.0f, 0.0f));
    }
}
