// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ kh1(lh1 lh1Var, String str, TLObject tLObject, int i, boolean z, TLRPC.TL_error tL_error, uec uecVar, boolean z2) {
        this.e = lh1Var;
        this.f = str;
        this.h = tLObject;
        this.d = i;
        this.b = z;
        this.n = tL_error;
        this.r = uecVar;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        TLObject tLObject = this.h;
        Serializable serializable = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                lh1 lh1Var = (lh1) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                uec uecVar = (uec) obj;
                th1 th1Var = lh1Var.a;
                ArrayList arrayList = th1Var.x;
                ArrayList arrayList2 = th1Var.w;
                arrayList.remove((String) serializable);
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i2 = this.d;
                boolean z2 = this.b;
                uec uecVar2 = null;
                if (z) {
                    th1Var.v0(i2, z2, false);
                } else {
                    boolean z3 = this.c;
                    if (tL_error == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error.text)) {
                        th1Var.w0(uecVar, z3, true);
                    } else {
                        uecVar.active = z2;
                        th1Var.v0(i2, z2, false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, th1Var.getResourceProvider(), th1Var.getParentActivity());
                        String M0 = oo6.M0(2131743121, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(2131743122, null);
                        alertDialog$Builder.j(oo6.M0(2131747396, null), new vi((Object) lh1Var, (Object) uecVar, z3, (byte) 4));
                        alertDialog$Builder.o();
                    }
                }
                i = ((e) th1Var).currentAccount;
                TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(th1Var.n0()));
                th1Var.getMessagesController().P5(uecVar.username, b2, uecVar.active);
                if (th1Var.y != 0 && arrayList2 != null) {
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (((uec) obj4).active) {
                            break;
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            uec uecVar3 = (uec) obj5;
                            if (uecVar3.editable) {
                                uecVar2 = uecVar3;
                            }
                        }
                    }
                    if (uecVar2 != null) {
                        th1Var.w0(uecVar2, true, false);
                        th1Var.getMessagesController().P5(uecVar2.username, b2, uecVar2.active);
                        break;
                    }
                }
                break;
            default:
                xoa xoaVar = (xoa) obj3;
                ms7 messagesStorage = xoaVar.getMessagesStorage();
                boolean z4 = this.b;
                messagesStorage.o1((ArrayList) serializable, true, false, false, 0, false, !z4 ? 1 : 0, 0L);
                an.h3(new mz7(xoaVar, this.c, (TLRPC.Message) tLObject, (ArrayList) obj2, z4, (ArrayList) obj, this.d));
                break;
        }
    }

    public /* synthetic */ kh1(xoa xoaVar, ArrayList arrayList, boolean z, boolean z2, TLRPC.Message message, ArrayList arrayList2, ArrayList arrayList3, int i) {
        this.e = xoaVar;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = message;
        this.n = arrayList2;
        this.r = arrayList3;
        this.d = i;
    }
}
