// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mva extends an9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final cu6 e = new cu6();
    public final /* synthetic */ tva f;

    public mva(tva tvaVar, Context context) {
        this.f = tvaVar;
        this.c = context;
        E();
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        cu6 cu6Var = this.e;
        cu6Var.b();
        tva tvaVar = this.f;
        long j = ztc.h(tvaVar.a).n;
        if (tvaVar.T1) {
            lva lvaVar = new lva();
            lvaVar.id = Long.MAX_VALUE;
            arrayList.add(lvaVar);
            cu6Var.k(lvaVar.id, lvaVar);
        }
        if (!ep7.s1(tvaVar.a).H.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ep7.s1(tvaVar.a).H.get(0);
            arrayList.add(dialog);
            cu6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ep7.s1(tvaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !gl3.B(j2)) {
                    if (gl3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        cu6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = ep7.s1(tvaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !dg2.r0(M0) && ((!M0.gigagroup || dg2.N(M0)) && (!dg2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            cu6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        zw1 zw1Var = tvaVar.Z1;
        if (zw1Var != null) {
            int i2 = zw1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) y40.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // gn9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // gn9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        TLRPC.Dialog dialog;
        if (co9Var.f != 0) {
            return;
        }
        xva xvaVar = (xva) co9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    tva tvaVar = this.f;
                    xvaVar.d((TLRPC.TL_forumTopic) tvaVar.P1.get(dialog), ep7.s1(tvaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    xvaVar.c(j, tvaVar.O1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        tva tvaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new on9(-1, cm.M((!tvaVar.b2 || tvaVar.i2[1] == null) ? 56.0f : 109.0f)));
        } else {
            kva kvaVar = new kva(this, context, tvaVar.K0);
            kvaVar.setLayoutParams(new on9(-1, cm.M(100.0f)));
            view = kvaVar;
        }
        return new lm9(view);
    }
}
