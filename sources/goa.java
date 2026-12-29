// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class goa extends bh9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final sp6 e = new sp6();
    public final /* synthetic */ noa f;

    public goa(noa noaVar, Context context) {
        this.f = noaVar;
        this.c = context;
        E();
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        sp6 sp6Var = this.e;
        sp6Var.b();
        noa noaVar = this.f;
        long j = t9f.h(noaVar.a).n;
        if (noaVar.T1) {
            foa foaVar = new foa();
            foaVar.id = Long.MAX_VALUE;
            arrayList.add(foaVar);
            sp6Var.k(foaVar.id, foaVar);
        }
        if (!mk7.w1(noaVar.a).H.isEmpty()) {
            g0c g0cVar = (g0c) mk7.w1(noaVar.a).H.get(0);
            arrayList.add(g0cVar);
            sp6Var.k(g0cVar.id, g0cVar);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = mk7.w1(noaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            g0c g0cVar2 = (g0c) arrayList3.get(i);
            if (g0cVar2 instanceof q0c) {
                long j2 = g0cVar2.id;
                if (j2 != j && !gj3.B(j2)) {
                    if (gj3.D(g0cVar2.id)) {
                        if (g0cVar2.folder_id == 1) {
                            arrayList2.add(g0cVar2);
                        } else {
                            arrayList.add(g0cVar2);
                        }
                        sp6Var.k(g0cVar2.id, g0cVar2);
                    } else {
                        bxb O0 = mk7.w1(noaVar.a).O0(Long.valueOf(-g0cVar2.id));
                        if (O0 != null && !qe2.r0(O0) && ((!O0.gigagroup || qe2.N(O0)) && (!qe2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                            if (g0cVar2.folder_id == 1) {
                                arrayList2.add(g0cVar2);
                            } else {
                                arrayList.add(g0cVar2);
                            }
                            sp6Var.k(g0cVar2.id, g0cVar2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        yv1 yv1Var = noaVar.Z1;
        if (yv1Var != null) {
            int i2 = yv1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((g0c) h50.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // gh9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // gh9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        g0c g0cVar;
        if (ci9Var.f != 0) {
            return;
        }
        qoa qoaVar = (qoa) ci9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                g0cVar = (g0c) arrayList.get(i2);
                if (g0cVar == null) {
                    noa noaVar = this.f;
                    qoaVar.d((TLRPC.TL_forumTopic) noaVar.P1.get(g0cVar), mk7.w1(noaVar.a).F2(g0cVar.id), false);
                    long j = g0cVar.id;
                    qoaVar.c(j, noaVar.O1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        g0cVar = null;
        if (g0cVar == null) {
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        noa noaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new oh9(-1, nm.M((!noaVar.b2 || noaVar.i2[1] == null) ? 56.0f : 109.0f)));
        } else {
            eoa eoaVar = new eoa(this, context, noaVar.K0);
            eoaVar.setLayoutParams(new oh9(-1, nm.M(100.0f)));
            view = eoaVar;
        }
        return new mg9(view);
    }
}
