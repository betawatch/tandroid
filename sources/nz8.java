// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class nz8 extends ky0 {
    public long h1;

    public nz8(Context context, long j, TL_stars.SavedStarGift savedStarGift, stb stbVar, iic iicVar) {
        super(1, stbVar, context, false);
        this.h1 = 0L;
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView b = u6f.b(context, 20.0f, xtb.G6, true, stbVar);
        b.setText(pf6.M0(2131749819, null));
        linearLayout.addView(b, tye.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
        TextView b2 = u6f.b(context, 14.0f, xtb.y6, false, stbVar);
        b2.setText(pf6.M0(2131749820, null));
        linearLayout.addView(b2, tye.k(22.0f, 4.33f, 22.0f, 10.0f, -1, -2));
        a61 a61Var = new a61(stbVar, context, true);
        t2b D = c3b.v(this.a, false).D(j, true);
        mz8 mz8Var = new mz8(context, this.a, 0, false, new me7(this, D, (byte) 9), new md8(this, a61Var, (byte) 16), null, stbVar);
        mz8Var.setSpanCount(3);
        mz8Var.setOverScrollMode(2);
        mz8Var.setScrollEnabled(false);
        linearLayout.addView(mz8Var, tye.k(11.0f, 0.0f, 11.0f, 0.0f, -1, -2));
        a61Var.i(pf6.M0(2131749821, null), false, true);
        linearLayout.addView(a61Var, tye.k(22.0f, 9.0f, 22.0f, 9.0f, -1, 48));
        a61Var.setEnabled(false);
        a61Var.setOnClickListener(new jg((Object) this, (Object) D, (Object) savedStarGift, (Object) iicVar, (byte) 15));
        this.N = linearLayout;
    }
}
