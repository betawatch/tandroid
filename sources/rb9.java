// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rb9 extends i01 {
    public long k1;

    public rb9(Context context, long j, TL_stars.SavedStarGift savedStarGift, h8c h8cVar, cyc cycVar) {
        super(1, h8cVar, context, false);
        this.k1 = 0L;
        E();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = lpf.b(context, 20.0f, l8c.A6, true, h8cVar);
        b.setText(xo6.M0(2131749748, null));
        linearLayout.addView(b, mgf.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = lpf.b(context, 14.0f, l8c.s6, false, h8cVar);
        b2.setText(xo6.M0(2131749749, null));
        linearLayout.addView(b2, mgf.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        f81 f81Var = new f81(h8cVar, context, true);
        pgb D = ygb.v(this.a, false).D(j, true);
        qb9 qb9Var = new qb9(context, this.a, 0, false, new nn7(this, D, (byte) 11), new ol8((Object) this, (Object) f81Var, (byte) 19), null, h8cVar);
        qb9Var.setSpanCount(3);
        qb9Var.setOverScrollMode(2);
        qb9Var.setScrollEnabled(false);
        linearLayout.addView(qb9Var, mgf.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        f81Var.i(xo6.M0(2131749750, null), false, true);
        linearLayout.addView(f81Var, mgf.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        f81Var.setEnabled(false);
        f81Var.setOnClickListener(new xh((Object) this, (Object) D, (Object) savedStarGift, (Object) cycVar, (byte) 16));
        this.Q = linearLayout;
    }
}
