// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fma extends gf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final wn6 e = new wn6();
    public final /* synthetic */ nma f;

    public fma(nma nmaVar, Context context) {
        this.f = nmaVar;
        this.c = context;
        E();
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        wn6 wn6Var = this.e;
        wn6Var.b();
        nma nmaVar = this.f;
        long j = njc.h(nmaVar.a).n;
        if (nmaVar.Q1) {
            ema emaVar = new ema();
            emaVar.id = Long.MAX_VALUE;
            arrayList.add(emaVar);
            wn6Var.k(emaVar.id, emaVar);
        }
        if (!xi7.s1(nmaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) xi7.s1(nmaVar.a).E.get(0);
            arrayList.add(dialog);
            wn6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = xi7.s1(nmaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !gi3.B(j2)) {
                    if (gi3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        wn6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = xi7.s1(nmaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !we2.r0(M0) && ((!M0.gigagroup || we2.N(M0)) && (!we2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            wn6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        kw1 kw1Var = nmaVar.W1;
        if (kw1Var != null) {
            int i2 = kw1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) k10.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // mf9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // mf9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        TLRPC.Dialog dialog;
        if (ig9Var.f != 0) {
            return;
        }
        qma qmaVar = (qma) ig9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    nma nmaVar = this.f;
                    qmaVar.d((TLRPC.TL_forumTopic) nmaVar.M1.get(dialog), xi7.s1(nmaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    qmaVar.c(j, nmaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        nma nmaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new uf9(-1, bm.M((!nmaVar.Y1 || nmaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            dma dmaVar = new dma(this, context, nmaVar.H0);
            dmaVar.setLayoutParams(new uf9(-1, bm.M(100.0f)));
            view = dmaVar;
        }
        return new re9(view);
    }
}
