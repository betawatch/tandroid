// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n29 extends vy0 {
    public long h1;

    public n29(Context context, long j, TL_stars.SavedStarGift savedStarGift, iwb iwbVar, ykc ykcVar) {
        super(1, iwbVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = n9f.b(context, 20.0f, nwb.G6, true, iwbVar);
        b.setText(kh6.M0(2131749821, null));
        linearLayout.addView(b, k1f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = n9f.b(context, 14.0f, nwb.y6, false, iwbVar);
        b2.setText(kh6.M0(2131749822, null));
        linearLayout.addView(b2, k1f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        l61 l61Var = new l61(iwbVar, context, true);
        j5b D = s5b.v(this.a, false).D(j, true);
        m29 m29Var = new m29(context, this.a, 0, false, new lg7(this, D, (byte) 9), new gg8(this, l61Var, (byte) 15), null, iwbVar);
        m29Var.setSpanCount(3);
        m29Var.setOverScrollMode(2);
        m29Var.setScrollEnabled(false);
        linearLayout.addView(m29Var, k1f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        l61Var.i(kh6.M0(2131749823, null), false, true);
        linearLayout.addView(l61Var, k1f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        l61Var.setEnabled(false);
        l61Var.setOnClickListener(new wg((Object) this, (Object) D, (Object) savedStarGift, (Object) ykcVar, (byte) 16));
        this.N = linearLayout;
    }
}
