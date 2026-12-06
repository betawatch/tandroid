// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jla extends be9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final qm6 e = new qm6();
    public final /* synthetic */ qla f;

    public jla(qla qlaVar, Context context) {
        this.f = qlaVar;
        this.c = context;
        E();
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        qm6 qm6Var = this.e;
        qm6Var.b();
        qla qlaVar = this.f;
        long j = uic.h(qlaVar.a).n;
        if (qlaVar.Q1) {
            ila ilaVar = new ila();
            ilaVar.id = Long.MAX_VALUE;
            arrayList.add(ilaVar);
            qm6Var.k(ilaVar.id, ilaVar);
        }
        if (!qh7.s1(qlaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) qh7.s1(qlaVar.a).E.get(0);
            arrayList.add(dialog);
            qm6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = qh7.s1(qlaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !ai3.B(j2)) {
                    if (ai3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        qm6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = qh7.s1(qlaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !se2.r0(M0) && ((!M0.gigagroup || se2.N(M0)) && (!se2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            qm6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        gw1 gw1Var = qlaVar.W1;
        if (gw1Var != null) {
            int i2 = gw1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) f10.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // ie9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // ie9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        TLRPC.Dialog dialog;
        if (ef9Var.f != 0) {
            return;
        }
        tla tlaVar = (tla) ef9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    qla qlaVar = this.f;
                    tlaVar.d((TLRPC.TL_forumTopic) qlaVar.M1.get(dialog), qh7.s1(qlaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    tlaVar.c(j, qlaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        qla qlaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new qe9(-1, ul.M((!qlaVar.Y1 || qlaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            hla hlaVar = new hla(this, context, qlaVar.H0);
            hlaVar.setLayoutParams(new qe9(-1, ul.M(100.0f)));
            view = hlaVar;
        }
        return new md9(view);
    }
}
