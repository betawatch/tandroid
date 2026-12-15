// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i39 extends vy0 {
    public long h1;

    public i39(Context context, long j, TL_stars.SavedStarGift savedStarGift, yxb yxbVar, pmc pmcVar) {
        super(1, yxbVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = kbf.b(context, 20.0f, cyb.A6, true, yxbVar);
        b.setText(hi6.M0(2131749818, null));
        linearLayout.addView(b, h3f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = kbf.b(context, 14.0f, cyb.s6, false, yxbVar);
        b2.setText(hi6.M0(2131749819, null));
        linearLayout.addView(b2, h3f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        o61 o61Var = new o61(yxbVar, context, true);
        u6b D = d7b.v(this.a, false).D(j, true);
        h39 h39Var = new h39(context, this.a, 0, false, new bh7(this, D, (byte) 9), new pe8((Object) this, (Object) o61Var, (byte) 17), null, yxbVar);
        h39Var.setSpanCount(3);
        h39Var.setOverScrollMode(2);
        h39Var.setScrollEnabled(false);
        linearLayout.addView(h39Var, h3f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        o61Var.i(hi6.M0(2131749820, null), false, true);
        linearLayout.addView(o61Var, h3f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        o61Var.setEnabled(false);
        o61Var.setOnClickListener(new wg((Object) this, (Object) D, (Object) savedStarGift, (Object) pmcVar, (byte) 16));
        this.N = linearLayout;
    }
}
