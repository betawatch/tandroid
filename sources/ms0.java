// default package

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ms0 extends rz0 {
    public final int O1;
    public final String P1;
    public hhc Q1;

    public ms0(e eVar, String str, og2 og2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.O1 = eVar.getCurrentAccount();
        this.P1 = str;
        R0();
        this.q1 = 0.6f;
        this.t1 = true;
        this.u1 = true;
        F();
        O0();
        ce9 ce9Var = this.j1;
        int i = this.s0;
        ce9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new l0(this, og2Var, (byte) 3));
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.O1, 0, false, new sq0(this, (byte) 1), this.H0);
        this.Q1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override // rz0
    public final CharSequence E0() {
        return this.P1;
    }
}
