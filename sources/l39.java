// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class l39 extends vy0 {
    public long h1;

    public l39(Context context, long j, TL_stars.SavedStarGift savedStarGift, cyb cybVar, umc umcVar) {
        super(1, cybVar, context, false);
        this.h1 = 0L;
        G();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = obf.b(context, 20.0f, gyb.A6, true, cybVar);
        b.setText(ki6.M0(2131749818, null));
        linearLayout.addView(b, l3f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = obf.b(context, 14.0f, gyb.s6, false, cybVar);
        b2.setText(ki6.M0(2131749819, null));
        linearLayout.addView(b2, l3f.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        o61 o61Var = new o61(cybVar, context, true);
        x6b D = g7b.v(this.a, false).D(j, true);
        k39 k39Var = new k39(context, this.a, 0, false, new eh7(this, D, (byte) 9), new se8((Object) this, (Object) o61Var, (byte) 17), null, cybVar);
        k39Var.setSpanCount(3);
        k39Var.setOverScrollMode(2);
        k39Var.setScrollEnabled(false);
        linearLayout.addView(k39Var, l3f.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        o61Var.i(ki6.M0(2131749820, null), false, true);
        linearLayout.addView(o61Var, l3f.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        o61Var.setEnabled(false);
        o61Var.setOnClickListener(new wg((Object) this, (Object) D, (Object) savedStarGift, (Object) umcVar, (byte) 16));
        this.N = linearLayout;
    }
}
