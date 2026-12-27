// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oa9 extends d01 {
    public long k1;

    public oa9(Context context, long j, TL_stars.SavedStarGift savedStarGift, bqd bqdVar, wfe wfeVar) {
        super(1, bqdVar, context, false);
        this.k1 = 0L;
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = q7h.b(context, 20.0f, fqd.A6, true, bqdVar);
        b.setText(oo6.M0(2131749747, null));
        linearLayout.addView(b, hyg.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = q7h.b(context, 14.0f, fqd.s6, false, bqdVar);
        b2.setText(oo6.M0(2131749748, null));
        linearLayout.addView(b2, hyg.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        y71 y71Var = new y71(bqdVar, context, true);
        kfb D = tfb.v(this.a, false).D(j, true);
        na9 na9Var = new na9(context, this.a, 0, false, new pm7(this, D, (byte) 11), new hk8(this, y71Var, (byte) 20), null, bqdVar);
        na9Var.setSpanCount(3);
        na9Var.setOverScrollMode(2);
        na9Var.setScrollEnabled(false);
        linearLayout.addView(na9Var, hyg.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        y71Var.i(oo6.M0(2131749749, null), false, true);
        linearLayout.addView(y71Var, hyg.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        y71Var.setEnabled(false);
        y71Var.setOnClickListener(new wh((Object) this, (Object) D, (Object) savedStarGift, (Object) wfeVar, (byte) 16));
        this.Q = linearLayout;
    }
}
