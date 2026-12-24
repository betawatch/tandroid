// default package

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gu0 extends k11 {
    public final int R1;
    public final String S1;
    public suc T1;

    public gu0(e eVar, String str, hj2 hj2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.R1 = eVar.getCurrentAccount();
        this.S1 = str;
        S0();
        this.t1 = 0.6f;
        this.w1 = true;
        this.x1 = true;
        E();
        P0();
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k0(this, hj2Var, (byte) 3));
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.R1, 0, false, new os0(this, (byte) 1), this.K0);
        this.T1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        return this.S1;
    }
}
