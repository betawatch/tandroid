// default package

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bu0 extends e11 {
    public final int R1;
    public final String S1;
    public wde T1;

    public bu0(e eVar, String str, yi2 yi2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.R1 = eVar.getCurrentAccount();
        this.S1 = str;
        S0();
        this.t1 = 0.6f;
        this.w1 = true;
        this.x1 = true;
        D();
        P0();
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k0(this, yi2Var, (byte) 3));
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.R1, 0, false, new js0(this, (byte) 1), this.K0);
        this.T1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return this.S1;
    }
}
