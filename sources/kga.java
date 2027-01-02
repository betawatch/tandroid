// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Calendar;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kga extends z79 {
    public final Context c;
    public final int d;
    public final ave e;
    public final yq f;
    public final ArrayList h = new ArrayList(10);
    public final ArrayList n = new ArrayList();
    public ifa r;
    public final /* synthetic */ yga s;

    public kga(yga ygaVar, Context context, int i, ave aveVar) {
        this.s = ygaVar;
        this.c = context;
        this.d = i;
        this.e = aveVar;
        this.f = new yq((Object) this, i, (Object) aveVar, (byte) 17);
        E();
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    public final void E() {
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.s.i1[8].a;
        int i = 0;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            n57 n57Var = (n57) arrayList2.get(i2);
            if (n57Var.X != i) {
                int i3 = n57Var.k.date;
                lgc lgcVar = new lgc();
                long j = i3;
                lgcVar.message = md6.u(j, false);
                lgcVar.id = 0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j * 1000);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                lgcVar.date = (int) (calendar.getTimeInMillis() / 1000);
                n57 n57Var2 = new n57(this.d, lgcVar, false, false);
                n57Var2.D = 10;
                n57Var2.U = s92.b;
                n57Var2.l0 = true;
                arrayList.add(n57Var2);
                i = n57Var.X;
            }
            arrayList.add(n57Var);
        }
    }

    @Override // d89
    public final int b() {
        return this.n.size();
    }

    @Override // d89
    public final int d(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                return s92.c((n57) arrayList.get(i)).ordinal();
            }
        }
        s92 s92Var = s92.a;
        return 0;
    }

    @Override // d89
    public final void f() {
        E();
        super.f();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i < arrayList.size()) {
                n57 n57Var = (n57) arrayList.get(i);
                s92 s92Var = s92.P[z89Var.f];
                s92 s92Var2 = s92.a;
                View view = z89Var.a;
                if (s92Var == s92Var2) {
                    ((nb2) view).O3(n57Var, null, false, false, false);
                } else {
                    ((pl1) view).setMessageObject(n57Var);
                }
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        s92 s92Var = s92.P[i];
        if (s92Var != s92.a) {
            return new k79(pl1.y(this.c, s92Var, false, this.e));
        }
        ave aveVar = this.e;
        lt0 lt0Var = new lt0(this.c, this.d, false, null, aveVar);
        lt0Var.setDelegate(this.f);
        return new k79(lt0Var);
    }
}
