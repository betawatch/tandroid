// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sx8 extends nx0 {
    public long l1;

    public sx8(Context context, long j, TL_stars.SavedStarGift savedStarGift, trb trbVar, fgc fgcVar) {
        super(1, trbVar, context, false);
        this.l1 = 0L;
        J();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = r4f.b(context, 20.0f, xrb.G6, true, trbVar);
        b.setText(xd6.M0(2131749819, null));
        linearLayout.addView(b, rwe.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = r4f.b(context, 14.0f, xrb.y6, false, trbVar);
        b2.setText(xd6.M0(2131749820, null));
        linearLayout.addView(b2, rwe.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        d51 d51Var = new d51(trbVar, context, true);
        v0b D = e1b.v(this.a, false).D(j, true);
        rx8 rx8Var = new rx8(context, this.a, 0, false, new sc7(this, D, (byte) 9), new rb8((Object) this, (Object) d51Var, (byte) 16), null, trbVar);
        rx8Var.setSpanCount(3);
        rx8Var.setOverScrollMode(2);
        rx8Var.setScrollEnabled(false);
        linearLayout.addView(rx8Var, rwe.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        d51Var.i(xd6.M0(2131749821, null), false, true);
        linearLayout.addView(d51Var, rwe.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        d51Var.setEnabled(false);
        d51Var.setOnClickListener(new cg((Object) this, (Object) D, (Object) savedStarGift, (Object) fgcVar, (byte) 15));
        this.O = linearLayout;
    }
}
