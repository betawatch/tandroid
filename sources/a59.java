// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a59 extends ry0 {
    public long h1;

    public a59(Context context, long j, TL_stars.SavedStarGift savedStarGift, k0c k0cVar, upc upcVar) {
        super(1, k0cVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = tef.b(context, 20.0f, p0c.A6, true, k0cVar);
        b.setText(wi6.M0(2131749781, null));
        linearLayout.addView(b, o6f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = tef.b(context, 14.0f, p0c.s6, false, k0cVar);
        b2.setText(wi6.M0(2131749782, null));
        linearLayout.addView(b2, o6f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        l61 l61Var = new l61(k0cVar, context, true);
        r8b D = a9b.v(this.a, false).D(j, true);
        z49 z49Var = new z49(context, this.a, 0, false, new ji7(this, D, (byte) 9), new if8((Object) this, (Object) l61Var, (byte) 18), null, k0cVar);
        z49Var.setSpanCount(3);
        z49Var.setOverScrollMode(2);
        z49Var.setScrollEnabled(false);
        linearLayout.addView(z49Var, o6f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        l61Var.i(wi6.M0(2131749783, null), false, true);
        linearLayout.addView(l61Var, o6f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        l61Var.setEnabled(false);
        l61Var.setOnClickListener(new wg((Object) this, (Object) D, (Object) savedStarGift, (Object) upcVar, (byte) 16));
        this.N = linearLayout;
    }
}
