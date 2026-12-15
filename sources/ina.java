// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ina extends zf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final ro6 e = new ro6();
    public final /* synthetic */ qna f;

    public ina(qna qnaVar, Context context) {
        this.f = qnaVar;
        this.c = context;
        E();
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        ro6 ro6Var = this.e;
        ro6Var.b();
        qna qnaVar = this.f;
        long j = wkc.h(qnaVar.a).n;
        if (qnaVar.Q1) {
            hna hnaVar = new hna();
            hnaVar.id = Long.MAX_VALUE;
            arrayList.add(hnaVar);
            ro6Var.k(hnaVar.id, hnaVar);
        }
        if (!ij7.s1(qnaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ij7.s1(qnaVar.a).E.get(0);
            arrayList.add(dialog);
            ro6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ij7.s1(qnaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !ri3.B(j2)) {
                    if (ri3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        ro6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = ij7.s1(qnaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            ro6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        gw1 gw1Var = qnaVar.W1;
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

    @Override // fg9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // fg9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        TLRPC.Dialog dialog;
        if (bh9Var.f != 0) {
            return;
        }
        tna tnaVar = (tna) bh9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    qna qnaVar = this.f;
                    tnaVar.d((TLRPC.TL_forumTopic) qnaVar.M1.get(dialog), ij7.s1(qnaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    tnaVar.c(j, qnaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        qna qnaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new ng9(-1, bm.M((!qnaVar.Y1 || qnaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            gna gnaVar = new gna(this, context, qnaVar.H0);
            gnaVar.setLayoutParams(new ng9(-1, bm.M(100.0f)));
            view = gnaVar;
        }
        return new kf9(view);
    }
}
