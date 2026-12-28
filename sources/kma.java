// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kma extends jf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final xo6 e = new xo6();
    public final /* synthetic */ rma f;

    public kma(rma rmaVar, Context context) {
        this.f = rmaVar;
        this.c = context;
        E();
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        xo6 xo6Var = this.e;
        xo6Var.b();
        rma rmaVar = this.f;
        long j = b6f.h(rmaVar.a).n;
        if (rmaVar.T1) {
            jma jmaVar = new jma();
            jmaVar.id = Long.MAX_VALUE;
            arrayList.add(jmaVar);
            xo6Var.k(jmaVar.id, jmaVar);
        }
        if (!gj7.w1(rmaVar.a).H.isEmpty()) {
            yxb yxbVar = (yxb) gj7.w1(rmaVar.a).H.get(0);
            arrayList.add(yxbVar);
            xo6Var.k(yxbVar.id, yxbVar);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = gj7.w1(rmaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            yxb yxbVar2 = (yxb) arrayList3.get(i);
            if (yxbVar2 instanceof iyb) {
                long j2 = yxbVar2.id;
                if (j2 != j && !fj3.B(j2)) {
                    if (fj3.D(yxbVar2.id)) {
                        if (yxbVar2.folder_id == 1) {
                            arrayList2.add(yxbVar2);
                        } else {
                            arrayList.add(yxbVar2);
                        }
                        xo6Var.k(yxbVar2.id, yxbVar2);
                    } else {
                        tub O0 = gj7.w1(rmaVar.a).O0(Long.valueOf(-yxbVar2.id));
                        if (O0 != null && !pe2.r0(O0) && ((!O0.gigagroup || pe2.N(O0)) && (!pe2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                            if (yxbVar2.folder_id == 1) {
                                arrayList2.add(yxbVar2);
                            } else {
                                arrayList.add(yxbVar2);
                            }
                            xo6Var.k(yxbVar2.id, yxbVar2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        yv1 yv1Var = rmaVar.Z1;
        if (yv1Var != null) {
            int i2 = yv1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((yxb) h50.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // of9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // of9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        yxb yxbVar;
        if (kg9Var.f != 0) {
            return;
        }
        uma umaVar = (uma) kg9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                yxbVar = (yxb) arrayList.get(i2);
                if (yxbVar == null) {
                    rma rmaVar = this.f;
                    umaVar.d((TLRPC.TL_forumTopic) rmaVar.P1.get(yxbVar), gj7.w1(rmaVar.a).F2(yxbVar.id), false);
                    long j = yxbVar.id;
                    umaVar.c(j, rmaVar.O1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        yxbVar = null;
        if (yxbVar == null) {
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        rma rmaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new wf9(-1, nm.M((!rmaVar.b2 || rmaVar.i2[1] == null) ? 56.0f : 109.0f)));
        } else {
            ima imaVar = new ima(this, context, rmaVar.K0);
            imaVar.setLayoutParams(new wf9(-1, nm.M(100.0f)));
            view = imaVar;
        }
        return new ue9(view);
    }
}
