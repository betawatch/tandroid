// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mpa extends ai9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final kp6 e = new kp6();
    public final /* synthetic */ tpa f;

    public mpa(tpa tpaVar, Context context) {
        this.f = tpaVar;
        this.c = context;
        E();
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        kp6 kp6Var = this.e;
        kp6Var.b();
        tpa tpaVar = this.f;
        long j = znc.h(tpaVar.a).n;
        if (tpaVar.Q1) {
            lpa lpaVar = new lpa();
            lpaVar.id = Long.MAX_VALUE;
            arrayList.add(lpaVar);
            kp6Var.k(lpaVar.id, lpaVar);
        }
        if (!pk7.u1(tpaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) pk7.u1(tpaVar.a).E.get(0);
            arrayList.add(dialog);
            kp6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = pk7.u1(tpaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !qi3.B(j2)) {
                    if (qi3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        kp6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = pk7.u1(tpaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            kp6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        zv1 zv1Var = tpaVar.W1;
        if (zv1Var != null) {
            int i2 = zv1Var.a;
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

    @Override // gi9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // gi9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        TLRPC.Dialog dialog;
        if (cj9Var.f != 0) {
            return;
        }
        wpa wpaVar = (wpa) cj9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    tpa tpaVar = this.f;
                    wpaVar.d((TLRPC.TL_forumTopic) tpaVar.M1.get(dialog), pk7.u1(tpaVar.a).C2(dialog.id), false);
                    long j = dialog.id;
                    wpaVar.c(j, tpaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        tpa tpaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new oi9(-1, bm.M((!tpaVar.Y1 || tpaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            kpa kpaVar = new kpa(this, context, tpaVar.H0);
            kpaVar.setLayoutParams(new oi9(-1, bm.M(100.0f)));
            view = kpaVar;
        }
        return new lh9(view);
    }
}
