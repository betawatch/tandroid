// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v09 extends ly0 {
    public long h1;

    public v09(Context context, long j, TL_stars.SavedStarGift savedStarGift, hvb hvbVar, xjc xjcVar) {
        super(1, hvbVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = n8f.b(context, 20.0f, lvb.G6, true, hvbVar);
        b.setText(ag6.M0(2131749819, null));
        linearLayout.addView(b, j0f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = n8f.b(context, 14.0f, lvb.y6, false, hvbVar);
        b2.setText(ag6.M0(2131749820, null));
        linearLayout.addView(b2, j0f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        b61 b61Var = new b61(hvbVar, context, true);
        f4b D = o4b.v(this.a, false).D(j, true);
        u09 u09Var = new u09(context, this.a, 0, false, new xe7(this, D, (byte) 9), new ue8(this, b61Var, (byte) 16), null, hvbVar);
        u09Var.setSpanCount(3);
        u09Var.setOverScrollMode(2);
        u09Var.setScrollEnabled(false);
        linearLayout.addView(u09Var, j0f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        b61Var.i(ag6.M0(2131749821, null), false, true);
        linearLayout.addView(b61Var, j0f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        b61Var.setEnabled(false);
        b61Var.setOnClickListener(new kg((Object) this, (Object) D, (Object) savedStarGift, (Object) xjcVar, (byte) 16));
        this.N = linearLayout;
    }
}
