// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cxa extends to9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final mv6 e = new mv6();
    public final /* synthetic */ jxa f;

    public cxa(jxa jxaVar, Context context) {
        this.f = jxaVar;
        this.c = context;
        E();
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        mv6 mv6Var = this.e;
        mv6Var.b();
        jxa jxaVar = this.f;
        long j = hwc.h(jxaVar.a).n;
        if (jxaVar.T1) {
            bxa bxaVar = new bxa();
            bxaVar.id = Long.MAX_VALUE;
            arrayList.add(bxaVar);
            mv6Var.k(bxaVar.id, bxaVar);
        }
        if (!pq7.v1(jxaVar.a).H.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) pq7.v1(jxaVar.a).H.get(0);
            arrayList.add(dialog);
            mv6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = pq7.v1(jxaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !km3.B(j2)) {
                    if (km3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        mv6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat N0 = pq7.v1(jxaVar.a).N0(Long.valueOf(-dialog2.id));
                        if (N0 != null && !hh2.r0(N0) && ((!N0.gigagroup || hh2.N(N0)) && (!hh2.T(N0) || N0.creator || (((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages) || N0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            mv6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        yx1 yx1Var = jxaVar.Z1;
        if (yx1Var != null) {
            int i2 = yx1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) y50.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // zo9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // zo9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        TLRPC.Dialog dialog;
        if (vp9Var.f != 0) {
            return;
        }
        mxa mxaVar = (mxa) vp9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    jxa jxaVar = this.f;
                    mxaVar.d((TLRPC.TL_forumTopic) jxaVar.P1.get(dialog), pq7.v1(jxaVar.a).E2(dialog.id), false);
                    long j = dialog.id;
                    mxaVar.c(j, jxaVar.O1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        jxa jxaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new hp9(-1, cn.M((!jxaVar.b2 || jxaVar.i2[1] == null) ? 56.0f : 109.0f)));
        } else {
            axa axaVar = new axa(this, context, jxaVar.K0);
            axaVar.setLayoutParams(new hp9(-1, cn.M(100.0f)));
            view = axaVar;
        }
        return new eo9(view);
    }
}
