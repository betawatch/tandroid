// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mz8 extends ky0 {
    public long h1;

    public mz8(Context context, long j, TL_stars.SavedStarGift savedStarGift, rtb rtbVar, hic hicVar) {
        super(1, rtbVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = t6f.b(context, 20.0f, wtb.G6, true, rtbVar);
        b.setText(of6.M0(2131749819, null));
        linearLayout.addView(b, sye.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = t6f.b(context, 14.0f, wtb.y6, false, rtbVar);
        b2.setText(of6.M0(2131749820, null));
        linearLayout.addView(b2, sye.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        a61 a61Var = new a61(rtbVar, context, true);
        s2b D = b3b.v(this.a, false).D(j, true);
        lz8 lz8Var = new lz8(context, this.a, 0, false, new le7(this, D, (byte) 9), new ld8(this, a61Var, (byte) 16), null, rtbVar);
        lz8Var.setSpanCount(3);
        lz8Var.setOverScrollMode(2);
        lz8Var.setScrollEnabled(false);
        linearLayout.addView(lz8Var, sye.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        a61Var.i(of6.M0(2131749821, null), false, true);
        linearLayout.addView(a61Var, sye.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        a61Var.setEnabled(false);
        a61Var.setOnClickListener(new jg((Object) this, (Object) D, (Object) savedStarGift, (Object) hicVar, (byte) 15));
        this.N = linearLayout;
    }
}
