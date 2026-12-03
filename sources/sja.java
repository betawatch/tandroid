// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sja extends lc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final bm6 e = new bm6();
    public final /* synthetic */ zja f;

    public sja(zja zjaVar, Context context) {
        this.f = zjaVar;
        this.c = context;
        E();
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        bm6 bm6Var = this.e;
        bm6Var.b();
        zja zjaVar = this.f;
        long j = ygc.h(zjaVar.a).n;
        if (zjaVar.Q1) {
            rja rjaVar = new rja();
            rjaVar.id = Long.MAX_VALUE;
            arrayList.add(rjaVar);
            bm6Var.k(rjaVar.id, rjaVar);
        }
        if (!ah7.s1(zjaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ah7.s1(zjaVar.a).E.get(0);
            arrayList.add(dialog);
            bm6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ah7.s1(zjaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !vh3.B(j2)) {
                    if (vh3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        bm6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = ah7.s1(zjaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !oe2.r0(M0) && ((!M0.gigagroup || oe2.N(M0)) && (!oe2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            bm6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        cw1 cw1Var = zjaVar.W1;
        if (cw1Var != null) {
            int i2 = cw1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) a10.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // sc9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // sc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        TLRPC.Dialog dialog;
        if (pd9Var.f != 0) {
            return;
        }
        cka ckaVar = (cka) pd9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    zja zjaVar = this.f;
                    ckaVar.d((TLRPC.TL_forumTopic) zjaVar.M1.get(dialog), ah7.s1(zjaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    ckaVar.c(j, zjaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        zja zjaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new bd9(-1, pl.M((!zjaVar.Y1 || zjaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            qja qjaVar = new qja(this, context, zjaVar.H0);
            qjaVar.setLayoutParams(new bd9(-1, pl.M(100.0f)));
            view = qjaVar;
        }
        return new wb9(view);
    }
}
