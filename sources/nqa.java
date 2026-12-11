// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nqa extends xe9 {
    public final Context c;
    public final int d;
    public final ewb e;
    public final lqa f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public hoa r;
    public final /* synthetic */ era s;

    public nqa(era eraVar, Context context, int i, ewb ewbVar) {
        this.s = eraVar;
        this.c = context;
        this.d = i;
        this.e = ewbVar;
        this.f = new lqa(this, i, ewbVar);
        E();
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList c = this.s.w1[8].c();
        int i = 0;
        for (int i2 = 0; i2 < c.size(); i2++) {
            ca7 ca7Var = (ca7) c.get(i2);
            if (ca7Var.X != i) {
                int i3 = ca7Var.k.date;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                long j = i3;
                tL_message.message = jh6.u(j, false);
                tL_message.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
                ca7 ca7Var2 = new ca7(this.d, tL_message, false, false);
                ca7Var2.D = 10;
                ca7Var2.U = 1;
                ca7Var2.l0 = true;
                arrayList.add(ca7Var2);
                i = ca7Var.X;
            }
            arrayList.add(ca7Var);
        }
    }

    @Override // df9
    public final int b() {
        return this.n.size();
    }

    @Override // df9
    public final int d(int i) {
        if (i < 0) {
            return 0;
        }
        ArrayList arrayList = this.n;
        if (i < arrayList.size()) {
            return ((ca7) arrayList.get(i)).U;
        }
        return 0;
    }

    @Override // df9
    public final void f() {
        E();
        super.f();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                ca7 ca7Var = (ca7) arrayList.get(i);
                int i2 = zf9Var.f;
                View view = zf9Var.a;
                if (i2 == 0) {
                    ((td2) view).A3(ca7Var, null, false, false, false, false);
                } else {
                    ((mm1) view).setMessageObject(ca7Var);
                }
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return new ie9(new mm1(this.e, this.c, false));
        }
        ewb ewbVar = this.e;
        mqa mqaVar = new mqa(this.c, this.d, false, null, ewbVar);
        mqaVar.setDelegate(this.f);
        return new ie9(mqaVar);
    }
}
