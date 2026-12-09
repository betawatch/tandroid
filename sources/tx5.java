// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tx5 extends gf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ wx5 n;

    public tx5(wx5 wx5Var, Context context) {
        this.n = wx5Var;
        this.c = context;
    }

    @Override // mf9
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof bz5) {
            ((bz5) view).a.getImageReceiver().c();
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new p03(this, str, b), 200L, 300L);
        }
    }

    @Override // mf9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // mf9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // mf9
    public final void f() {
        super.f();
        wx5 wx5Var = this.n;
        tx5 tx5Var = wx5Var.s;
        if (tx5Var == null || wx5Var.y) {
            return;
        }
        wx5Var.r.setVisibility(tx5Var.b() == 2 ? 0 : 4);
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        px2 px2Var;
        CharSequence charSequence;
        if (ig9Var.f == 0) {
            bz5 bz5Var = (bz5) ig9Var.a;
            boolean z = this.h;
            wx5 wx5Var = this.n;
            if (z) {
                px2Var = (px2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                px2Var = (px2) wx5Var.w.get(i - 2);
                charSequence = null;
            }
            bz5Var.a(px2Var, charSequence);
            boolean containsKey = wx5Var.E.containsKey(px2Var.b);
            mi2 mi2Var = bz5Var.e;
            if (mi2Var != null) {
                mi2Var.a(containsKey, false);
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            gtb gtbVar = new gtb(context);
            int i2 = nwb.G6;
            gtbVar.g(i2, i2);
            gtbVar.u(kh6.M0(2131745091, null), "", false, R.drawable.msg_shareout, false);
            view = gtbVar;
        } else {
            view = i == 2 ? new ska(context, (op9) null) : new bz5(context, true);
        }
        return new re9(view);
    }
}
