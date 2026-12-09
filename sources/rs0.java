// default package

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rs0 extends wz0 {
    public final int O1;
    public final String P1;
    public bic Q1;

    public rs0(e eVar, String str, sg2 sg2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.O1 = eVar.getCurrentAccount();
        this.P1 = str;
        R0();
        this.q1 = 0.6f;
        this.t1 = true;
        this.u1 = true;
        G();
        O0();
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l0(this, sg2Var, (byte) 3));
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.O1, 0, false, new xq0(this, (byte) 1), this.H0);
        this.Q1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.P1;
    }
}
