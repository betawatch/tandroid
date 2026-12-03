// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class boa extends kc9 {
    public final Context c;
    public final int d;
    public final rtb e;
    public final zna f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public xla r;
    public final /* synthetic */ toa s;

    public boa(toa toaVar, Context context, int i, rtb rtbVar) {
        this.s = toaVar;
        this.c = context;
        this.d = i;
        this.e = rtbVar;
        this.f = new zna(this, i, rtbVar);
        E();
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            s87 s87Var = (s87) c.get(i2);
            if (s87Var.X != i) {
                int i3 = s87Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = of6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                s87 s87Var2 = new s87(this.d, tL_message, false, false);
                s87Var2.D = 10;
                s87Var2.U = 1;
                s87Var2.l0 = true;
                arrayList.add(s87Var2);
                i = s87Var.X;
            }
            arrayList.add(s87Var);
        }
    }

    @Override // rc9
    public final int b() {
        return this.n.size();
    }

    @Override // rc9
    public final int d(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.n;
        if (i < arrayList.size()) {
            return ((s87) arrayList.get(i)).U;
        }
        return 0;
    }

    @Override // rc9
    public final void f() {
        E();
        super.f();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                s87 s87Var = (s87) arrayList.get(i);
                int i2 = od9Var.f;
                View view = od9Var.a;
                if (i2 == 0) {
                    ((ld2) view).z3(s87Var, null, false, false, false, false);
                } else {
                    ((em1) view).setMessageObject(s87Var);
                }
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return new vb9(new em1(this.e, this.c, false));
        }
        rtb rtbVar = this.e;
        aoa aoaVar = new aoa(this.c, this.d, false, null, rtbVar);
        aoaVar.setDelegate(this.f);
        return new vb9(aoaVar);
    }
}
