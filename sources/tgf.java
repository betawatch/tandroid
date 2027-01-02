// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tgf extends nz0 {
    public static final /* synthetic */ int W1 = 0;
    public final long R1;
    public final pd9 S1;
    public final c01 T1;
    public final c01 U1;
    public zb V1;

    public tgf(Activity activity, int i, long j, pd9 pd9Var, ave aveVar) {
        super(2, aveVar, (Context) activity, false);
        c01 c01Var = new c01(this, true);
        this.T1 = c01Var;
        this.U1 = new c01(this, false);
        this.a = i;
        this.R1 = j;
        this.S1 = pd9Var;
        D();
        this.B1 = pm.M(6.0f);
        this.C1 = pm.M(-18.0f);
        float f = this.v0 / pm.p;
        this.n1.y().a(1, R.drawable.msg_close).setContentDescription(md6.M0(2131751964, null));
        this.n1.setActionBarMenuOnItemClick(new d0f(this, (byte) 7));
        z85 z85Var = new z85(3);
        z85Var.O = new rv(this, (byte) 24);
        this.m1.setLayoutManager(z85Var);
        this.m1.setPadding(pm.M(8.0f) + this.v0, 0, pm.M(8.0f) + this.v0, pm.M(80.0f));
        this.m1.setItemSelectorColorProvider(new o7f((byte) 16));
        this.m1.setOnItemClickListener(new d4b((Object) this, (byte) 21));
        this.m1.l(new uha(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(activity);
        fwe.h(eve.b5, aveVar, frameLayout);
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        e61Var.i(md6.M0(2131747363, null), false, true);
        e61Var.setOnClickListener(new t4f(this, (byte) 3));
        float f2 = f + 14.0f;
        frameLayout.addView(e61Var, f2i.d(-1, 48.0f, jq7.D1, f2, 16.0f, f2, 16.0f));
        this.b.addView(frameLayout, f2i.e(-1, -2, 87));
        this.V1.O(false);
        c01Var.a();
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        zb zbVar = new zb(this, a89Var, getContext(), this.a, new kxa(this, (byte) 12), this.K0, (byte) 7);
        this.V1 = zbVar;
        return zbVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131749253, null);
    }

    public final void U0() {
        int i = 0;
        while (true) {
            a89 a89Var = this.m1;
            if (i >= a89Var.getChildCount()) {
                return;
            }
            if (a89Var.getChildAt(i) instanceof fl4) {
                c01 c01Var = this.T1;
                if (c01Var.c) {
                    c01Var = this.U1;
                }
                c01Var.a();
                return;
            }
            i++;
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        c01 c01Var = this.T1;
        if (c01Var.d >= 0) {
            ConnectionsManager.getInstance(((tgf) c01Var.g).a).cancelRequest(c01Var.d, true);
            c01Var.d = -1;
        }
        c01 c01Var2 = this.U1;
        if (c01Var2.d >= 0) {
            ConnectionsManager.getInstance(((tgf) c01Var2.g).a).cancelRequest(c01Var2.d, true);
            c01Var2.d = -1;
        }
        super.dismiss();
    }
}
