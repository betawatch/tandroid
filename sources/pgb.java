// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class pgb extends LinearLayout {
    public final TextView a;
    public final TextView b;

    public pgb(hvb hvbVar, Context context, boolean z) {
        super(context);
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        tg4.x(textView, lvb.j5, hvbVar, 1, 20.0f);
        addView(textView, j0f.t(-1, -2, 55, 27, 16, 27, z ? 4 : 13));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        jwb.X(textView2, lvb.q5, hvbVar);
        textView2.setTextSize(1, 14.0f);
        if (z) {
            addView(textView2, j0f.t(-1, -2, 55, 27, 0, 27, 13));
        }
    }
}
