// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ona extends fg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final wo6 e = new wo6();
    public final /* synthetic */ wna f;

    public ona(wna wnaVar, Context context) {
        this.f = wnaVar;
        this.c = context;
        E();
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        wo6 wo6Var = this.e;
        wo6Var.b();
        wna wnaVar = this.f;
        long j = ilc.h(wnaVar.a).n;
        if (wnaVar.Q1) {
            nna nnaVar = new nna();
            nnaVar.id = Long.MAX_VALUE;
            arrayList.add(nnaVar);
            wo6Var.k(nnaVar.id, nnaVar);
        }
        if (!oj7.s1(wnaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) oj7.s1(wnaVar.a).E.get(0);
            arrayList.add(dialog);
            wo6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = oj7.s1(wnaVar.a).y;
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
                        wo6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = oj7.s1(wnaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            wo6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        gw1 gw1Var = wnaVar.W1;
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

    @Override // lg9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // lg9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        TLRPC.Dialog dialog;
        if (hh9Var.f != 0) {
            return;
        }
        zna znaVar = (zna) hh9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    wna wnaVar = this.f;
                    znaVar.d((TLRPC.TL_forumTopic) wnaVar.M1.get(dialog), oj7.s1(wnaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    znaVar.c(j, wnaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        wna wnaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new tg9(-1, bm.M((!wnaVar.Y1 || wnaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            mna mnaVar = new mna(this, context, wnaVar.H0);
            mnaVar.setLayoutParams(new tg9(-1, bm.M(100.0f)));
            view = mnaVar;
        }
        return new qf9(view);
    }
}
