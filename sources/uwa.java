// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uwa extends no9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final fv6 e = new fv6();
    public final /* synthetic */ bxa f;

    public uwa(bxa bxaVar, Context context) {
        this.f = bxaVar;
        this.c = context;
        E();
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        fv6 fv6Var = this.e;
        fv6Var.b();
        bxa bxaVar = this.f;
        long j = mfe.h(bxaVar.a).n;
        if (bxaVar.T1) {
            twa twaVar = new twa();
            twaVar.id = Long.MAX_VALUE;
            arrayList.add(twaVar);
            fv6Var.k(twaVar.id, twaVar);
        }
        if (!kq7.w1(bxaVar.a).H.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) kq7.w1(bxaVar.a).H.get(0);
            arrayList.add(dialog);
            fv6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = kq7.w1(bxaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !dm3.B(j2)) {
                    if (dm3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        fv6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat O0 = kq7.w1(bxaVar.a).O0(Long.valueOf(-dialog2.id));
                        if (O0 != null && !yg2.r0(O0) && ((!O0.gigagroup || yg2.N(O0)) && (!yg2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            fv6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        rx1 rx1Var = bxaVar.Z1;
        if (rx1Var != null) {
            int i2 = rx1Var.a;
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

    @Override // to9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // to9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        TLRPC.Dialog dialog;
        if (pp9Var.f != 0) {
            return;
        }
        exa exaVar = (exa) pp9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    bxa bxaVar = this.f;
                    exaVar.d((TLRPC.TL_forumTopic) bxaVar.P1.get(dialog), kq7.w1(bxaVar.a).F2(dialog.id), false);
                    long j = dialog.id;
                    exaVar.c(j, bxaVar.O1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        bxa bxaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new bp9(-1, an.M((!bxaVar.b2 || bxaVar.i2[1] == null) ? 56.0f : 109.0f)));
        } else {
            swa swaVar = new swa(this, context, bxaVar.K0);
            swaVar.setLayoutParams(new bp9(-1, an.M(100.0f)));
            view = swaVar;
        }
        return new yn9(view);
    }
}
