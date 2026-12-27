// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h0b extends no9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ s1b r;

    public h0b(s1b s1bVar, Context context) {
        this.r = s1bVar;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (this.e) {
            return;
        }
        t5d t5dVar = new t5d();
        TLRPC.InputUser s1 = eVar.getMessagesController().s1(F());
        t5dVar.user_id = s1;
        if (s1 instanceof TLRPC.TL_inputUserEmpty) {
            return;
        }
        t5dVar.limit = 100;
        t5dVar.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(t5dVar, new sja(this, (byte) 1));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        s1b s1bVar = this.r;
        long j = s1bVar.c1;
        return dm3.B(j) ? s1bVar.k1.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        TLRPC.User b2;
        return (this.d.isEmpty() || (b2 = this.r.k1.getMessagesController().b2(Long.valueOf(F()))) == null || b2.bot || b2.self || zfe.z(b2)) ? false : true;
    }

    @Override // to9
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

    @Override // to9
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof ow6)) {
                ((ow6) view).b(R.drawable.msg_groups_create, 5, qo6.a0(null, null, 2131751668, zfe.k(this.r.k1.getMessagesController().b2(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof pc9) {
            pc9 pc9Var = (pc9) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            pc9Var.t((TLRPC.Chat) arrayList.get(i), null, null, null, false, false);
            pc9Var.P = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        pc9 pc9Var;
        s1b s1bVar = this.r;
        krd krdVar = s1bVar.u1;
        Context context = this.c;
        if (i == 14) {
            pc9 pc9Var2 = new pc9(context, krdVar);
            pc9Var2.I0 = true;
            pc9Var = pc9Var2;
        } else {
            if (i == 15) {
                wj G = s1b.G(6, s1bVar.c1, krdVar, context);
                G.setLayoutParams(new bp9(-1, -1));
                return new yn9(G);
            }
            if (i != 25) {
                it4 it4Var = new it4(context, krdVar);
                it4Var.setIsSingleCell(true);
                it4Var.x = false;
                it4Var.setViewType(1);
                pc9Var = it4Var;
            } else {
                ow6 ow6Var = new ow6(context, krdVar);
                ow6Var.a(ord.p6, ord.o6);
                ow6Var.setTextLeft(an.C);
                pc9Var = ow6Var;
            }
        }
        return qz6.h(pc9Var, pc9Var, -1, -2);
    }
}
