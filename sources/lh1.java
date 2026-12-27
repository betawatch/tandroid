// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ lh1(mh1 mh1Var, String str, TLObject tLObject, int i, boolean z, TLRPC.TL_error tL_error, cgc cgcVar, boolean z2) {
        this.e = mh1Var;
        this.f = str;
        this.h = tLObject;
        this.d = i;
        this.b = z;
        this.n = tL_error;
        this.r = cgcVar;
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
                mh1 mh1Var = (mh1) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                cgc cgcVar = (cgc) obj;
                uh1 uh1Var = mh1Var.a;
                ArrayList arrayList = uh1Var.x;
                ArrayList arrayList2 = uh1Var.w;
                arrayList.remove((String) serializable);
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i2 = this.d;
                boolean z2 = this.b;
                cgc cgcVar2 = null;
                if (z) {
                    uh1Var.v0(i2, z2, false);
                } else {
                    boolean z3 = this.c;
                    if (tL_error == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error.text)) {
                        uh1Var.w0(cgcVar, z3, true);
                    } else {
                        cgcVar.active = z2;
                        uh1Var.v0(i2, z2, false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uh1Var.getResourceProvider(), uh1Var.getParentActivity());
                        String M0 = qo6.M0(2131743121, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131743122, null);
                        alertDialog$Builder.j(qo6.M0(2131747396, null), new vi((Object) mh1Var, (Object) cgcVar, z3, (byte) 4));
                        alertDialog$Builder.o();
                    }
                }
                i = ((e) uh1Var).currentAccount;
                TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(uh1Var.n0()));
                uh1Var.getMessagesController().P5(cgcVar.username, b2, cgcVar.active);
                if (uh1Var.y != 0 && arrayList2 != null) {
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (((cgc) obj4).active) {
                            break;
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            cgc cgcVar3 = (cgc) obj5;
                            if (cgcVar3.editable) {
                                cgcVar2 = cgcVar3;
                            }
                        }
                    }
                    if (cgcVar2 != null) {
                        uh1Var.w0(cgcVar2, true, false);
                        uh1Var.getMessagesController().P5(cgcVar2.username, b2, cgcVar2.active);
                        break;
                    }
                }
                break;
            default:
                wpa wpaVar = (wpa) obj3;
                at7 messagesStorage = wpaVar.getMessagesStorage();
                boolean z4 = this.b;
                messagesStorage.o1((ArrayList) serializable, true, false, false, 0, false, !z4 ? 1 : 0, 0L);
                an.h3(new a08(wpaVar, this.c, (TLRPC.Message) tLObject, (ArrayList) obj2, z4, (ArrayList) obj, this.d));
                break;
        }
    }

    public /* synthetic */ lh1(wpa wpaVar, ArrayList arrayList, boolean z, boolean z2, TLRPC.Message message, ArrayList arrayList2, ArrayList arrayList3, int i) {
        this.e = wpaVar;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = message;
        this.n = arrayList2;
        this.r = arrayList3;
        this.d = i;
    }
}
