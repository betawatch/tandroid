// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lna extends cg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final to6 e = new to6();
    public final /* synthetic */ tna f;

    public lna(tna tnaVar, Context context) {
        this.f = tnaVar;
        this.c = context;
        E();
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        to6 to6Var = this.e;
        to6Var.b();
        tna tnaVar = this.f;
        long j = dlc.h(tnaVar.a).n;
        if (tnaVar.Q1) {
            kna knaVar = new kna();
            knaVar.id = Long.MAX_VALUE;
            arrayList.add(knaVar);
            to6Var.k(knaVar.id, knaVar);
        }
        if (!lj7.s1(tnaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) lj7.s1(tnaVar.a).E.get(0);
            arrayList.add(dialog);
            to6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = lj7.s1(tnaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !si3.B(j2)) {
                    if (si3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        to6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = lj7.s1(tnaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            to6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        gw1 gw1Var = tnaVar.W1;
        if (gw1Var != null) {
            int i2 = gw1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) o40.h(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // ig9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // ig9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        TLRPC.Dialog dialog;
        if (eh9Var.f != 0) {
            return;
        }
        wna wnaVar = (wna) eh9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    tna tnaVar = this.f;
                    wnaVar.d((TLRPC.TL_forumTopic) tnaVar.M1.get(dialog), lj7.s1(tnaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    wnaVar.c(j, tnaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        tna tnaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new qg9(-1, bm.M((!tnaVar.Y1 || tnaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            jna jnaVar = new jna(this, context, tnaVar.H0);
            jnaVar.setLayoutParams(new qg9(-1, bm.M(100.0f)));
            view = jnaVar;
        }
        return new nf9(view);
    }
}
