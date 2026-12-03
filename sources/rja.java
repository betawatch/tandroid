// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rja extends kc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final zl6 e = new zl6();
    public final /* synthetic */ yja f;

    public rja(yja yjaVar, Context context) {
        this.f = yjaVar;
        this.c = context;
        E();
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        zl6 zl6Var = this.e;
        zl6Var.b();
        yja yjaVar = this.f;
        long j = xgc.h(yjaVar.a).n;
        if (yjaVar.Q1) {
            qja qjaVar = new qja();
            qjaVar.id = Long.MAX_VALUE;
            arrayList.add(qjaVar);
            zl6Var.k(qjaVar.id, qjaVar);
        }
        if (!yg7.s1(yjaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) yg7.s1(yjaVar.a).E.get(0);
            arrayList.add(dialog);
            zl6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = yg7.s1(yjaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !uh3.B(j2)) {
                    if (uh3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        zl6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = yg7.s1(yjaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !ne2.r0(M0) && ((!M0.gigagroup || ne2.N(M0)) && (!ne2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            zl6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        bw1 bw1Var = yjaVar.W1;
        if (bw1Var != null) {
            int i2 = bw1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) z00.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // rc9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // rc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        TLRPC.Dialog dialog;
        if (od9Var.f != 0) {
            return;
        }
        bka bkaVar = (bka) od9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    yja yjaVar = this.f;
                    bkaVar.d((TLRPC.TL_forumTopic) yjaVar.M1.get(dialog), yg7.s1(yjaVar.a).A2(dialog.id), false);
                    long j = dialog.id;
                    bkaVar.c(j, yjaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        yja yjaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new ad9(-1, ol.M((!yjaVar.Y1 || yjaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            pja pjaVar = new pja(this, context, yjaVar.H0);
            pjaVar.setLayoutParams(new ad9(-1, ol.M(100.0f)));
            view = pjaVar;
        }
        return new vb9(view);
    }
}
