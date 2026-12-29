// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class era extends bh9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;
    public boolean h;
    public int n;
    public final /* synthetic */ nsa r;

    public era(nsa nsaVar, Context context) {
        this.r = nsaVar;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 14 || i == 25;
    }

    public final void E(long j) {
        e eVar = this.r.k1;
        if (this.e) {
            return;
        }
        p0e p0eVar = new p0e();
        sbc s1 = eVar.getMessagesController().s1(F());
        p0eVar.user_id = s1;
        if (s1 instanceof ubc) {
            return;
        }
        p0eVar.limit = 100;
        p0eVar.max_id = j;
        this.e = true;
        f();
        this.n = eVar.getConnectionsManager().sendRequest(p0eVar, new dra(this, (byte) 0));
        eVar.getConnectionsManager().bindRequestToGuid(this.n, eVar.getClassGuid());
    }

    public final long F() {
        nsa nsaVar = this.r;
        long j = nsaVar.c1;
        return gj3.B(j) ? nsaVar.k1.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L))).user_id : j;
    }

    public final boolean G() {
        k2d b2;
        return (this.d.isEmpty() || (b2 = this.r.k1.getMessagesController().b2(Long.valueOf(F()))) == null || b2.bot || b2.self || faf.z(b2)) ? false : true;
    }

    @Override // gh9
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

    @Override // gh9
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

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 14) {
            if (i2 == 25 && (view instanceof br6)) {
                ((br6) view).b(R.drawable.msg_groups_create, 5, fj6.a0(null, null, 2131751668, faf.k(this.r.k1.getMessagesController().b2(Long.valueOf(F())), true)), true);
                return;
            }
            return;
        }
        if (view instanceof l59) {
            l59 l59Var = (l59) view;
            if (G()) {
                i--;
            }
            ArrayList arrayList = this.d;
            l59Var.w((bxb) arrayList.get(i), null, null, null, false, false);
            l59Var.P = (i == arrayList.size() - 1 && this.h) ? false : true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        l59 l59Var;
        nsa nsaVar = this.r;
        ule uleVar = nsaVar.u1;
        Context context = this.c;
        if (i == 14) {
            l59 l59Var2 = new l59(context, uleVar);
            l59Var2.I0 = true;
            l59Var = l59Var2;
        } else {
            if (i == 15) {
                nj G = nsa.G(6, nsaVar.c1, uleVar, context);
                G.setLayoutParams(new oh9(-1, -1));
                return new mg9(G);
            }
            if (i != 25) {
                lp4 lp4Var = new lp4(context, uleVar);
                lp4Var.setIsSingleCell(true);
                lp4Var.x = false;
                lp4Var.setViewType(1);
                l59Var = lp4Var;
            } else {
                br6 br6Var = new br6(context, uleVar);
                br6Var.a(yle.p6, yle.o6);
                br6Var.setTextLeft(nm.C);
                l59Var = br6Var;
            }
        }
        return zt6.i(l59Var, l59Var, -1, -2);
    }
}
