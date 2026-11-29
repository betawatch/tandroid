// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ila extends t99 {
    public final Context c;
    public final int d;
    public final wqb e;
    public final gla f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public eja r;
    public final /* synthetic */ zla s;

    public ila(zla zlaVar, Context context, int i, wqb wqbVar) {
        this.s = zlaVar;
        this.c = context;
        this.d = i;
        this.e = wqbVar;
        this.f = new gla(this, i, wqbVar);
        E();
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            s67 s67Var = (s67) c.get(i2);
            if (s67Var.X != i) {
                int i3 = s67Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = nd6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                s67 s67Var2 = new s67(this.d, tL_message, false, false);
                s67Var2.D = 10;
                s67Var2.U = 1;
                s67Var2.l0 = true;
                arrayList.add(s67Var2);
                i = s67Var.X;
            }
            arrayList.add(s67Var);
        }
    }

    @Override // aa9
    public final int b() {
        return this.n.size();
    }

    @Override // aa9
    public final int d(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.n;
        if (i < arrayList.size()) {
            return ((s67) arrayList.get(i)).U;
        }
        return 0;
    }

    @Override // aa9
    public final void f() {
        E();
        super.f();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                s67 s67Var = (s67) arrayList.get(i);
                int i2 = xa9Var.f;
                View view = xa9Var.a;
                if (i2 == 0) {
                    ((bd2) view).z3(s67Var, null, false, false, false, false);
                } else {
                    ((dm1) view).setMessageObject(s67Var);
                }
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return new e99(new dm1(this.e, this.c, false));
        }
        wqb wqbVar = this.e;
        hla hlaVar = new hla(this.c, this.d, false, null, wqbVar);
        hlaVar.setDelegate(this.f);
        return new e99(hlaVar);
    }
}
