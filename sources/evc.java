// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class evc extends k11 {
    public static final /* synthetic */ int W1 = 0;
    public final long R1;
    public final pu9 S1;
    public final dvc T1;
    public final dvc U1;
    public zb V1;

    public evc(Activity activity, int i, long j, pu9 pu9Var, h8c h8cVar) {
        super(2, h8cVar, (Context) activity, false);
        dvc dvcVar = new dvc(this, true);
        this.T1 = dvcVar;
        this.U1 = new dvc(this, false);
        this.a = i;
        this.R1 = j;
        this.S1 = pu9Var;
        E();
        float f = this.v0 / cn.p;
        this.n1.y().a(1, R.drawable.msg_close).setContentDescription(xo6.M0(2131751964, null));
        this.n1.setActionBarMenuOnItemClick(new v49(this, (byte) 26));
        ai5 ai5Var = new ai5(3);
        ai5Var.O = new wt0(this, (byte) 20);
        this.m1.setLayoutManager(ai5Var);
        this.m1.setPadding(cn.M(8.0f) + this.v0, 0, cn.M(8.0f) + this.v0, cn.M(80.0f));
        this.m1.setItemSelectorColorProvider(new w5c((byte) 18));
        this.m1.setOnItemClickListener(new jzb((Object) this, (byte) 16));
        this.m1.l(new ucb(this, (byte) 10));
        FrameLayout frameLayout = new FrameLayout(activity);
        n9c.h(l8c.b5, h8cVar, frameLayout);
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.i(xo6.M0(2131747393, null), false, true);
        f81Var.setOnClickListener(new hpc(this, (byte) 1));
        float f2 = f + 16.0f;
        frameLayout.addView(f81Var, mgf.d(-1, 48.0f, j38.D1, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, mgf.e(-1, -2, 87));
        this.V1.O(false);
        dvcVar.a();
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        zb zbVar = new zb(this, uo9Var, getContext(), this.a, new zib(this, (byte) 12), this.K0, (byte) 6);
        this.V1 = zbVar;
        return zbVar;
    }

    @Override // k11
    public final CharSequence F0() {
        return xo6.M0(2131749250, null);
    }

    public final void U0() {
        int i = 0;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i >= uo9Var.getChildCount()) {
                return;
            }
            if (uo9Var.getChildAt(i) instanceof pt4) {
                dvc dvcVar = this.T1;
                if (dvcVar.e) {
                    dvcVar = this.U1;
                }
                dvcVar.a();
                return;
            }
            i++;
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        dvc dvcVar = this.T1;
        if (dvcVar.f >= 0) {
            ConnectionsManager.getInstance(dvcVar.g.a).cancelRequest(dvcVar.f, true);
            dvcVar.f = -1;
        }
        dvc dvcVar2 = this.U1;
        if (dvcVar2.f >= 0) {
            ConnectionsManager.getInstance(dvcVar2.g.a).cancelRequest(dvcVar2.f, true);
            dvcVar2.f = -1;
        }
        super.dismiss();
    }
}
