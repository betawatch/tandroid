// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class iza extends on9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ t0b r;

    public iza(t0b t0bVar, Context context) {
        this.r = t0bVar;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (this.e) {
            return;
        }
        l4d l4dVar = new l4d();
        TLRPC.InputUser s1 = eVar.getMessagesController().s1(F());
        l4dVar.user_id = s1;
        if (s1 instanceof TLRPC.TL_inputUserEmpty) {
            return;
        }
        l4dVar.limit = 100;
        l4dVar.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(l4dVar, new sia(this, (byte) 1));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        t0b t0bVar = this.r;
        long j = t0bVar.c1;
        return cm3.B(j) ? t0bVar.k1.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User b2;
        return (this.d.isEmpty() || (b2 = this.r.k1.getMessagesController().b2(Long.valueOf(F()))) == null || b2.bot || b2.self || nee.z(b2)) ? false : true;
    }

    @Override // un9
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

    @Override // un9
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

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof mw6)) {
                ((mw6) view).b(R.drawable.msg_groups_create, 5, oo6.a0(null, null, 2131751668, nee.k(this.r.k1.getMessagesController().b2(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof qb9) {
            qb9 qb9Var = (qb9) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            qb9Var.t((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            qb9Var.P = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        qb9 qb9Var;
        t0b t0bVar = this.r;
        bqd bqdVar = t0bVar.u1;
        Context context = this.c;
        if (i == 14) {
            qb9 qb9Var2 = new qb9(context, bqdVar);
            qb9Var2.I0 = true;
            qb9Var = qb9Var2;
        } else {
            if (i == 15) {
                wj G = t0b.G(6, t0bVar.c1, bqdVar, context);
                G.setLayoutParams(new co9(-1, -1));
                return new zm9(G);
            }
            if (i != 25) {
                ht4 ht4Var = new ht4(context, bqdVar);
                ht4Var.setIsSingleCell(true);
                ht4Var.x = false;
                ht4Var.setViewType(1);
                qb9Var = ht4Var;
            } else {
                mw6 mw6Var = new mw6(context, bqdVar);
                mw6Var.a(fqd.p6, fqd.o6);
                mw6Var.setTextLeft(an.C);
                qb9Var = mw6Var;
            }
        }
        return cz6.h(qb9Var, qb9Var, -1, -2);
    }
}
