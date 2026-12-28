// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eqa extends jf9 {
    public final Context c;
    public final int d;
    public final wie e;
    public final dqa f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public roa r;
    public final /* synthetic */ uqa s;

    public eqa(uqa uqaVar, Context context, int i, wie wieVar) {
        this.s = uqaVar;
        this.c = context;
        this.d = i;
        this.e = wieVar;
        this.f = new dqa(this, i, wieVar);
        E();
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.i1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            xa7 xa7Var = (xa7) arrayList2.get(i2);
            if (xa7Var.X != i) {
                int i3 = xa7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = ki6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                xa7 xa7Var2 = new xa7(this.d, tL_message, false, false);
                xa7Var2.D = 10;
                xa7Var2.U = ub2.b;
                xa7Var2.l0 = true;
                arrayList.add(xa7Var2);
                i = xa7Var.X;
            }
            arrayList.add(xa7Var);
        }
    }

    @Override // of9
    public final int b() {
        return this.n.size();
    }

    @Override // of9
    public final int d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                return ub2.c((xa7) arrayList.get(i)).ordinal();
            }
        }
        ub2 ub2Var = ub2.a;
        return 0;
    }

    @Override // of9
    public final void f() {
        E();
        super.f();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                xa7 xa7Var = (xa7) arrayList.get(i);
                ub2 ub2Var = ub2.P[kg9Var.f];
                ub2 ub2Var2 = ub2.a;
                View view = kg9Var.a;
                if (ub2Var == ub2Var2) {
                    ((od2) view).M3(xa7Var, null, false, false, false);
                } else {
                    ((om1) view).setMessageObject(xa7Var);
                }
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        ub2 ub2Var = ub2.P[i];
        if (ub2Var != ub2.a) {
            return new ue9(om1.z(this.c, ub2Var, false, this.e));
        }
        wie wieVar = this.e;
        zt0 zt0Var = new zt0(this.c, this.d, false, null, wieVar);
        zt0Var.setDelegate(this.f);
        return new ue9(zt0Var);
    }
}
