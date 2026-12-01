// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cja extends tb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final fl6 e = new fl6();
    public final /* synthetic */ jja f;

    public cja(jja jjaVar, Context context) {
        this.f = jjaVar;
        this.c = context;
        E();
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        fl6 fl6Var = this.e;
        fl6Var.b();
        jja jjaVar = this.f;
        long j = dgc.h(jjaVar.a).n;
        if (jjaVar.Q1) {
            bja bjaVar = new bja();
            bjaVar.id = Long.MAX_VALUE;
            arrayList.add(bjaVar);
            fl6Var.k(bjaVar.id, bjaVar);
        }
        if (!fg7.s1(jjaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) fg7.s1(jjaVar.a).E.get(0);
            arrayList.add(dialog);
            fl6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = fg7.s1(jjaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !bh3.B(j2)) {
                    if (bh3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        fl6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = fg7.s1(jjaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !ae2.r0(M0) && ((!M0.gigagroup || ae2.N(M0)) && (!ae2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            fl6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        ov1 ov1Var = jjaVar.W1;
        if (ov1Var != null) {
            int i2 = ov1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) m00.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // cc9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // cc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        TLRPC.Dialog dialog;
        if (zc9Var.f != 0) {
            return;
        }
        mja mjaVar = (mja) zc9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    jja jjaVar = this.f;
                    mjaVar.d((TLRPC.TL_forumTopic) jjaVar.M1.get(dialog), fg7.s1(jjaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    mjaVar.c(j, jjaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        jja jjaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new lc9(-1, gl.M((!jjaVar.Y1 || jjaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            aja ajaVar = new aja(this, context, jjaVar.H0);
            ajaVar.setLayoutParams(new lc9(-1, gl.M(100.0f)));
            view = ajaVar;
        }
        return new eb9(view);
    }
}
