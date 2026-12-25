// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cwa extends tn9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final jv6 e = new jv6();
    public final /* synthetic */ jwa f;

    public cwa(jwa jwaVar, Context context) {
        this.f = jwaVar;
        this.c = context;
        E();
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        jv6 jv6Var = this.e;
        jv6Var.b();
        jwa jwaVar = this.f;
        long j = yuc.h(jwaVar.a).n;
        if (jwaVar.T1) {
            bwa bwaVar = new bwa();
            bwaVar.id = Long.MAX_VALUE;
            arrayList.add(bwaVar);
            jv6Var.k(bwaVar.id, bwaVar);
        }
        if (!cq7.w1(jwaVar.a).H.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) cq7.w1(jwaVar.a).H.get(0);
            arrayList.add(dialog);
            jv6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = cq7.w1(jwaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !im3.B(j2)) {
                    if (im3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        jv6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat O0 = cq7.w1(jwaVar.a).O0(Long.valueOf(-dialog2.id));
                        if (O0 != null && !fh2.r0(O0) && ((!O0.gigagroup || fh2.N(O0)) && (!fh2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            jv6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        wx1 wx1Var = jwaVar.Z1;
        if (wx1Var != null) {
            int i2 = wx1Var.a;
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

    @Override // zn9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // zn9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        TLRPC.Dialog dialog;
        if (vo9Var.f != 0) {
            return;
        }
        mwa mwaVar = (mwa) vo9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    jwa jwaVar = this.f;
                    mwaVar.d((TLRPC.TL_forumTopic) jwaVar.P1.get(dialog), cq7.w1(jwaVar.a).F2(dialog.id), false);
                    long j = dialog.id;
                    mwaVar.c(j, jwaVar.O1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        jwa jwaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new ho9(-1, cn.M((!jwaVar.b2 || jwaVar.i2[1] == null) ? 56.0f : 109.0f)));
        } else {
            awa awaVar = new awa(this, context, jwaVar.K0);
            awaVar.setLayoutParams(new ho9(-1, cn.M(100.0f)));
            view = awaVar;
        }
        return new en9(view);
    }
}
