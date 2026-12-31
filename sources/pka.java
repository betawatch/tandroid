// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pka extends qb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ tla r;

    public pka(tla tlaVar, Context context) {
        this.r = tlaVar;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (this.e) {
            return;
        }
        r9e r9eVar = new r9e();
        w7c s1 = eVar.getMessagesController().s1(F());
        r9eVar.user_id = s1;
        if (s1 instanceof y7c) {
            return;
        }
        r9eVar.limit = 100;
        r9eVar.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(r9eVar, new oka(this, (byte) 0));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        tla tlaVar = this.r;
        long j = tlaVar.c1;
        return nth.B(j) ? tlaVar.k1.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        s8d b2;
        return (this.d.isEmpty() || (b2 = this.r.k1.getMessagesController().b2(Long.valueOf(F()))) == null || b2.bot || b2.self || iif.z(b2)) ? false : true;
    }

    @Override // vb9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 1;
        }
        int size = arrayList.size();
        if (arrayList.isEmpty()) {
            return size;
        }
        if (G()) {
            size++;
        }
        return !this.h ? size + 1 : size;
    }

    @Override // vb9
    public final int d(int i) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty() && !this.e) {
            return 15;
        }
        if (G()) {
            if (i == 0) {
                return 25;
            }
            i--;
        }
        return i < arrayList.size() ? 14 : 16;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof kn6)) {
                ((kn6) view).b(R.drawable.msg_groups_create, 5, rf6.a0(null, null, 2131751668, iif.k(this.r.k1.getMessagesController().b2(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof f09) {
            f09 f09Var = (f09) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            f09Var.v((iqb) arrayList.get(i), null, null, null, false, false);
            f09Var.P = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        f09 f09Var;
        tla tlaVar = this.r;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        if (i == 14) {
            f09 f09Var2 = new f09(context, wueVar);
            f09Var2.I0 = true;
            f09Var = f09Var2;
        } else {
            if (i == 15) {
                pj G = tla.G(6, tlaVar.c1, wueVar, context);
                G.setLayoutParams(new dc9(-1, -1));
                return new bb9(G);
            }
            if (i != 25) {
                zm4 zm4Var = new zm4(context, wueVar);
                zm4Var.setIsSingleCell(true);
                zm4Var.x = false;
                zm4Var.setViewType(1);
                f09Var = zm4Var;
            } else {
                kn6 kn6Var = new kn6(context, wueVar);
                kn6Var.a(ave.p6, ave.o6);
                kn6Var.setTextLeft(pm.C);
                f09Var = kn6Var;
            }
        }
        return zo6.j(f09Var, f09Var, -1, -2);
    }
}
