// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j69 extends nz0 {
    public final ArrayList R1;
    public final ArrayList S1;
    public final jlb T1;
    public final e45 U1;
    public i69 V1;
    public g69 W1;

    public j69(e eVar, vsd vsdVar, jlb jlbVar) {
        super(eVar, false);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.t1 = 0.3f;
        this.T1 = jlbVar;
        ArrayList<vhc> arrayList = vsdVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            vhc vhcVar = arrayList.get(i);
            i++;
            vhc vhcVar2 = vhcVar;
            ylc ylcVar = vhcVar2.peer;
            if (ylcVar != null && pth.n(ylcVar) != (-jlbVar.id)) {
                this.S1.add(vhcVar2);
            }
        }
        ls0 ls0Var = new ls0(getContext(), this.K0, this.m1);
        ls0Var.setClickable(true);
        ls0Var.setOrientation(1);
        ls0Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        fwe.h(eve.b5, this.K0, ls0Var);
        e45 e45Var = new e45(getContext(), this.K0);
        this.U1 = e45Var;
        e45Var.k();
        e45Var.setCounterColor(-6785796);
        e45Var.setOnClickListener(new pr8(this, jlbVar, (byte) 5));
        ls0Var.addView(e45Var, f2i.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(ls0Var, f2i.f(-2.0f, -1, 87, i2, 0, i2, 0));
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, 0, i3, pm.M(64.0f));
        this.m1.setOnItemClickListener(new k0(this, jlbVar, (byte) 20));
        D();
        S0();
        U0(false);
        w31.a(this.c, new j00((byte) 12));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        return new xc(this, (byte) 20);
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131753276, null);
    }

    public final void U0(boolean z) {
        e45 e45Var = this.U1;
        e45Var.setShowZero(false);
        ArrayList arrayList = this.R1;
        if (arrayList.size() > 1) {
            e45Var.i(md6.M0(2131753271, null), z, true);
        } else {
            e45Var.i(md6.M0(2131753276, null), z, true);
        }
        e45Var.c(arrayList.size(), z);
        e45Var.setEnabled(arrayList.size() > 0);
    }

    @Override // ny0
    public final void j0() {
        this.W1.start();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = new g69(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.W1.cancel();
    }
}
