// default package

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qs0 extends nz0 {
    public final int R1;
    public final String S1;
    public jgf T1;

    public qs0(e eVar, String str, fe2 fe2Var) {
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
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, 0);
        this.m1.setOnItemClickListener(new k0(this, fe2Var, (byte) 3));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.R1, 0, false, new ar0(this, (byte) 1), this.K0);
        this.T1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return this.S1;
    }
}
