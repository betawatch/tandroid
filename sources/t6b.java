// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class t6b extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public t6b(ave aveVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        vd4.x(textView, eve.d5, aveVar, 1, 20.0f);
        addView(textView, f2i.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        fwe.X(textView2, eve.k5, aveVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, f2i.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
