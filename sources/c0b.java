// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c0b extends on9 {
    public final Context c;
    public final int d;
    public final bqd e;
    public final a0b f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public cya r;
    public final /* synthetic */ t0b s;

    public c0b(t0b t0bVar, Context context, int i, bqd bqdVar) {
        this.s = t0bVar;
        this.c = context;
        this.d = i;
        this.e = bqdVar;
        this.f = new a0b(this, i, bqdVar);
        E();
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.i1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            hh7 hh7Var = (hh7) arrayList2.get(i2);
            if (hh7Var.X != i) {
                int i3 = hh7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = oo6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                hh7 hh7Var2 = new hh7(this.d, tL_message, false, false);
                hh7Var2.D = 10;
                hh7Var2.U = wd2.b;
                hh7Var2.l0 = true;
                arrayList.add(hh7Var2);
                i = hh7Var.X;
            }
            arrayList.add(hh7Var);
        }
    }

    @Override // un9
    public final int b() {
        return this.n.size();
    }

    @Override // un9
    public final int d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                return wd2.c((hh7) arrayList.get(i)).ordinal();
            }
        }
        wd2 wd2Var = wd2.a;
        return 0;
    }

    @Override // un9
    public final void f() {
        E();
        super.f();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                hh7 hh7Var = (hh7) arrayList.get(i);
                wd2 wd2Var = wd2.P[qo9Var.f];
                wd2 wd2Var2 = wd2.a;
                View view = qo9Var.a;
                if (wd2Var == wd2Var2) {
                    ((vf2) view).M3(hh7Var, null, false, false, false);
                } else {
                    ((yn1) view).setMessageObject(hh7Var);
                }
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        wd2 wd2Var = wd2.P[i];
        if (wd2Var != wd2.a) {
            return new zm9(yn1.x(this.c, wd2Var, false, this.e));
        }
        bqd bqdVar = this.e;
        b0b b0bVar = new b0b(this.c, this.d, false, null, bqdVar);
        b0bVar.setDelegate(this.f);
        return new zm9(b0bVar);
    }
}
