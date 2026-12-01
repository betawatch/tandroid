// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bja extends sb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final gl6 e = new gl6();
    public final /* synthetic */ ija f;

    public bja(ija ijaVar, Context context) {
        this.f = ijaVar;
        this.c = context;
        E();
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        gl6 gl6Var = this.e;
        gl6Var.b();
        ija ijaVar = this.f;
        long j = bgc.h(ijaVar.a).n;
        if (ijaVar.Q1) {
            aja ajaVar = new aja();
            ajaVar.id = Long.MAX_VALUE;
            arrayList.add(ajaVar);
            gl6Var.k(ajaVar.id, ajaVar);
        }
        if (!fg7.s1(ijaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) fg7.s1(ijaVar.a).E.get(0);
            arrayList.add(dialog);
            gl6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = fg7.s1(ijaVar.a).y;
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
                        gl6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = fg7.s1(ijaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !ae2.r0(M0) && ((!M0.gigagroup || ae2.N(M0)) && (!ae2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            gl6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        ov1 ov1Var = ijaVar.W1;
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

    @Override // bc9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // bc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        TLRPC.Dialog dialog;
        if (yc9Var.f != 0) {
            return;
        }
        lja ljaVar = (lja) yc9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    ija ijaVar = this.f;
                    ljaVar.d((TLRPC.TL_forumTopic) ijaVar.M1.get(dialog), fg7.s1(ijaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    ljaVar.c(j, ijaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        ija ijaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new kc9(-1, gl.M((!ijaVar.Y1 || ijaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            zia ziaVar = new zia(this, context, ijaVar.H0);
            ziaVar.setLayoutParams(new kc9(-1, gl.M(100.0f)));
            view = ziaVar;
        }
        return new db9(view);
    }
}
