// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qga extends k99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final ej6 e = new ej6();
    public final /* synthetic */ xga f;

    public qga(xga xgaVar, Context context) {
        this.f = xgaVar;
        this.c = context;
        E();
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        ej6 ej6Var = this.e;
        ej6Var.b();
        xga xgaVar = this.f;
        long j = pdc.h(xgaVar.a).n;
        if (xgaVar.U1) {
            pga pgaVar = new pga();
            pgaVar.id = Long.MAX_VALUE;
            arrayList.add(pgaVar);
            ej6Var.k(pgaVar.id, pgaVar);
        }
        if (!ce7.s1(xgaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ce7.s1(xgaVar.a).E.get(0);
            arrayList.add(dialog);
            ej6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ce7.s1(xgaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !fg3.B(j2)) {
                    if (fg3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        ej6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = ce7.s1(xgaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !fd2.r0(M0) && ((!M0.gigagroup || fd2.N(M0)) && (!fd2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            ej6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        cv1 cv1Var = xgaVar.a2;
        if (cv1Var != null) {
            int i2 = cv1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) b00.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // r99
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // r99
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        TLRPC.Dialog dialog;
        if (na9Var.f != 0) {
            return;
        }
        aha ahaVar = (aha) na9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    xga xgaVar = this.f;
                    ahaVar.d((TLRPC.TL_forumTopic) xgaVar.Q1.get(dialog), ce7.s1(xgaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    ahaVar.c(j, xgaVar.P1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        xga xgaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new z99(-1, gl.M((!xgaVar.c2 || xgaVar.j2[1] == null) ? 56.0f : 109.0f)));
        } else {
            oga ogaVar = new oga(this, context, xgaVar.J0);
            ogaVar.setLayoutParams(new z99(-1, gl.M(100.0f)));
            view = ogaVar;
        }
        return new v89(view);
    }
}
