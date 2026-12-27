// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uva extends on9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final dv6 e = new dv6();
    public final /* synthetic */ bwa f;

    public uva(bwa bwaVar, Context context) {
        this.f = bwaVar;
        this.c = context;
        E();
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        dv6 dv6Var = this.e;
        dv6Var.b();
        bwa bwaVar = this.f;
        long j = aee.h(bwaVar.a).n;
        if (bwaVar.T1) {
            tva tvaVar = new tva();
            tvaVar.id = Long.MAX_VALUE;
            arrayList.add(tvaVar);
            dv6Var.k(tvaVar.id, tvaVar);
        }
        if (!wp7.w1(bwaVar.a).H.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) wp7.w1(bwaVar.a).H.get(0);
            arrayList.add(dialog);
            dv6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = wp7.w1(bwaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !cm3.B(j2)) {
                    if (cm3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        dv6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat O0 = wp7.w1(bwaVar.a).O0(Long.valueOf(-dialog2.id));
                        if (O0 != null && !xg2.r0(O0) && ((!O0.gigagroup || xg2.N(O0)) && (!xg2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            dv6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        qx1 qx1Var = bwaVar.Z1;
        if (qx1Var != null) {
            int i2 = qx1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) w50.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // un9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // un9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        TLRPC.Dialog dialog;
        if (qo9Var.f != 0) {
            return;
        }
        ewa ewaVar = (ewa) qo9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    bwa bwaVar = this.f;
                    ewaVar.d((TLRPC.TL_forumTopic) bwaVar.P1.get(dialog), wp7.w1(bwaVar.a).F2(dialog.id), false);
                    long j = dialog.id;
                    ewaVar.c(j, bwaVar.O1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        bwa bwaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new co9(-1, an.M((!bwaVar.b2 || bwaVar.i2[1] == null) ? 56.0f : 109.0f)));
        } else {
            sva svaVar = new sva(this, context, bwaVar.K0);
            svaVar.setLayoutParams(new co9(-1, an.M(100.0f)));
            view = svaVar;
        }
        return new zm9(view);
    }
}
