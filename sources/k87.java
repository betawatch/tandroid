// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k87 extends sd9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ rm0 d;
    public final /* synthetic */ m10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ a38 h;

    public k87(a38 a38Var, Context context, rm0 rm0Var, m10 m10Var, boolean z) {
        this.h = a38Var;
        this.c = context;
        this.d = rm0Var;
        this.e = m10Var;
        this.f = z;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((e97) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        w87 d;
        a38 a38Var = this.h;
        ArrayList arrayList = a38Var.u0;
        e97 e97Var = (e97) arrayList.get((arrayList.size() - 1) - i);
        View view = ue9Var.a;
        if (!(view instanceof ld2)) {
            if (view instanceof em1) {
                ((em1) view).setMessageObject(e97Var);
                return;
            }
            return;
        }
        ld2 ld2Var = (ld2) view;
        z87 z87Var = a38Var.v0;
        if (z87Var == null || (d = z87Var.d(e97Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        z87 z87Var2 = a38Var.v0;
        ld2Var.z3(e97Var, z87Var2, z87Var2 != null, z, false, false);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        m87 m87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new dd9(new i87(this, context, m87Var));
        }
        j87 j87Var = new j87(this, context, nic.t0, m87Var);
        j87Var.i6 = true;
        return new dd9(j87Var);
    }
}
