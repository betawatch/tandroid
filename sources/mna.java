// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mna extends dg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final uo6 e = new uo6();
    public final /* synthetic */ una f;

    public mna(una unaVar, Context context) {
        this.f = unaVar;
        this.c = context;
        E();
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        uo6 uo6Var = this.e;
        uo6Var.b();
        una unaVar = this.f;
        long j = glc.h(unaVar.a).n;
        if (unaVar.Q1) {
            lna lnaVar = new lna();
            lnaVar.id = Long.MAX_VALUE;
            arrayList.add(lnaVar);
            uo6Var.k(lnaVar.id, lnaVar);
        }
        if (!mj7.s1(unaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) mj7.s1(unaVar.a).E.get(0);
            arrayList.add(dialog);
            uo6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = mj7.s1(unaVar.a).y;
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
                        uo6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = mj7.s1(unaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            uo6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        gw1 gw1Var = unaVar.W1;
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

    @Override // jg9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // jg9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        TLRPC.Dialog dialog;
        if (fh9Var.f != 0) {
            return;
        }
        xna xnaVar = (xna) fh9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    una unaVar = this.f;
                    xnaVar.d((TLRPC.TL_forumTopic) unaVar.M1.get(dialog), mj7.s1(unaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    xnaVar.c(j, unaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        una unaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new rg9(-1, bm.M((!unaVar.Y1 || unaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            kna knaVar = new kna(this, context, unaVar.H0);
            knaVar.setLayoutParams(new rg9(-1, bm.M(100.0f)));
            view = knaVar;
        }
        return new of9(view);
    }
}
