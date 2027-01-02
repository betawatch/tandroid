// default package

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ni3 extends ok3 {
    public final /* synthetic */ ck3 f0;
    public final /* synthetic */ dk3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni3(dk3 dk3Var, dk3 dk3Var2, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, erc ercVar, ck3 ck3Var) {
        super(dk3Var2, context, i, i2, z, arrayList, i3, ercVar);
        this.g0 = dk3Var;
        this.f0 = ck3Var;
    }

    @Override // ok3
    public final void K() {
        this.g0.presentFragment(new pt());
    }

    @Override // ok3
    public final void L() {
        dk3 dk3Var = this.g0;
        bf bfVar = new bf(3, null, dk3Var.getParentActivity());
        erc ercVar = dk3Var.K;
        boolean z = false;
        if (ercVar instanceof frc) {
            Bundle h = s98.h(0, "step");
            Boolean bool = dk3Var.K.has_username;
            if (bool != null) {
                h.putBoolean("forcePublic", bool.booleanValue());
            }
            xi1 xi1Var = new xi1(h);
            xi1Var.x0 = new p((Object) dk3Var, (Object) xi1Var, (Object) bfVar, (byte) 8);
            dk3Var.presentFragment(xi1Var);
            return;
        }
        if (ercVar instanceof grc) {
            Bundle bundle = new Bundle();
            bundle.putLongArray("result", dk3Var.K.bot_participant ? new long[]{dk3Var.getUserConfig().e(), dk3Var.L} : new long[]{dk3Var.getUserConfig().e()});
            Boolean bool2 = dk3Var.K.forum;
            bundle.putInt("chatType", (bool2 == null || !bool2.booleanValue()) ? 4 : 5);
            bundle.putBoolean("canToggleTopics", false);
            ue5 ue5Var = new ue5(bundle);
            ue5Var.a0 = new xy6(dk3Var, bfVar, z, (byte) 29);
            dk3Var.presentFragment(ue5Var);
        }
    }

    @Override // ok3
    public final void M(w8d w8dVar) {
        int i;
        i = ((e) this.g0).currentAccount;
        rd7.w1(i).L3(null, w8dVar, null, 0, null, false, false);
    }

    @Override // ok3
    public final boolean O() {
        return this.g0.W0 == 0;
    }

    @Override // ok3, d89
    public final void f() {
        b();
        int i = ck3.P;
        try {
            super.f();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        dk3 dk3Var = this.g0;
        if (dk3Var.W0 == 15) {
            dk3Var.n0.setVisibility(this.Y ? 8 : 0);
        }
    }

    @Override // ok3, bg3
    public final void n(fg3 fg3Var) {
        int i;
        if (fg3Var.getMessage() != null) {
            dk3 dk3Var = this.g0;
            t5f t5fVar = dk3Var.getMessagesController().m4;
            long j = -fg3Var.getDialogId();
            i = ((e) dk3Var).currentAccount;
            xvb g = t5fVar.g(j, n57.j2(i, fg3Var.getMessage().k, true, false));
            if (g != null) {
                if (dk3Var.q2) {
                    dk3Var.r3(fg3Var.getDialogId(), g.id, false, null);
                } else {
                    dp4.m(dk3Var, -fg3Var.getDialogId(), g, 0);
                }
            }
        }
    }

    @Override // ok3, bg3
    public final void v(fg3 fg3Var) {
        ck3 ck3Var = this.f0;
        ck3Var.a.getClass();
        this.g0.L4(fg3Var, RecyclerView.U(fg3Var), 0.0f, ck3Var.d);
    }
}
