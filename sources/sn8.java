// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class sn8 extends lz0 {
    public lfc O1;
    public final b7b P1;
    public boolean Q1;
    public int R1;

    public sn8(Activity activity, stb stbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, stbVar);
        o0(xtb.v0(xtb.a7, stbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = ol.M(12.0f);
        this.P1 = p7b.g0(tL_statsPollStats.votes_graph, pf6.M0(2131746833, null), 2, false);
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, ol.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        r6 w = this.k1.w();
        w.a(-1, R.drawable.ic_close_white);
        w.setTranslationX(-ol.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = zg7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        byte b = 0;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new pc(b), new rn8(y0Var, b));
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new zw4((Object) this, (byte) 29), this.H0);
        this.O1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // lz0
    public final CharSequence E0() {
        return pf6.M0(2131746834, null);
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        try {
            int v0 = xtb.v0(xtb.a7, this.H0);
            if (this.Q1 && v0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = v0;
            o0(v0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
