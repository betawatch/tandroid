// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class j39 extends vy0 {
    public long h1;

    public j39(Context context, long j, TL_stars.SavedStarGift savedStarGift, ayb aybVar, rmc rmcVar) {
        super(1, aybVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = mbf.b(context, 20.0f, eyb.A6, true, aybVar);
        b.setText(ii6.M0(2131749818, null));
        linearLayout.addView(b, j3f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = mbf.b(context, 14.0f, eyb.s6, false, aybVar);
        b2.setText(ii6.M0(2131749819, null));
        linearLayout.addView(b2, j3f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        o61 o61Var = new o61(aybVar, context, true);
        v6b D = e7b.v(this.a, false).D(j, true);
        i39 i39Var = new i39(context, this.a, 0, false, new ch7(this, D, (byte) 9), new qe8((Object) this, (Object) o61Var, (byte) 17), null, aybVar);
        i39Var.setSpanCount(3);
        i39Var.setOverScrollMode(2);
        i39Var.setScrollEnabled(false);
        linearLayout.addView(i39Var, j3f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        o61Var.i(ii6.M0(2131749820, null), false, true);
        linearLayout.addView(o61Var, j3f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        o61Var.setEnabled(false);
        o61Var.setOnClickListener(new wg((Object) this, (Object) D, (Object) savedStarGift, (Object) rmcVar, (byte) 16));
        this.N = linearLayout;
    }
}
