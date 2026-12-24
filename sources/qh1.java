// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ qh1(rh1 rh1Var, String str, TLObject tLObject, int i, boolean z, TLRPC.TL_error tL_error, TLRPC.TL_username tL_username, boolean z2) {
        this.e = rh1Var;
        this.f = str;
        this.h = tLObject;
        this.d = i;
        this.b = z;
        this.n = tL_error;
        this.r = tL_username;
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
                rh1 rh1Var = (rh1) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) obj;
                ai1 ai1Var = rh1Var.a;
                ArrayList arrayList = ai1Var.x;
                ArrayList arrayList2 = ai1Var.w;
                arrayList.remove((String) serializable);
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i2 = this.d;
                boolean z2 = this.b;
                TLRPC.TL_username tL_username2 = null;
                if (z) {
                    ai1Var.u0(i2, z2, false);
                } else {
                    boolean z3 = this.c;
                    if (tL_error == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error.text)) {
                        ai1Var.w0(tL_username, z3, true);
                    } else {
                        tL_username.active = z2;
                        ai1Var.u0(i2, z2, false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ai1Var.getResourceProvider(), ai1Var.getParentActivity());
                        String M0 = xo6.M0(2131743118, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = xo6.M0(2131743119, null);
                        alertDialog$Builder.j(xo6.M0(2131747393, null), new wi((Object) rh1Var, (Object) tL_username, z3, (byte) 4));
                        alertDialog$Builder.o();
                    }
                }
                i = ((e) ai1Var).currentAccount;
                TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(ai1Var.m0()));
                ai1Var.getMessagesController().N5(tL_username.username, a2, tL_username.active);
                if (ai1Var.y != 0 && arrayList2 != null) {
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (((TLRPC.TL_username) obj4).active) {
                            break;
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            TLRPC.TL_username tL_username3 = (TLRPC.TL_username) obj5;
                            if (tL_username3.editable) {
                                tL_username2 = tL_username3;
                            }
                        }
                    }
                    if (tL_username2 != null) {
                        ai1Var.w0(tL_username2, true, false);
                        ai1Var.getMessagesController().N5(tL_username2.username, a2, tL_username2.active);
                        break;
                    }
                }
                break;
            default:
                eqa eqaVar = (eqa) obj3;
                et7 messagesStorage = eqaVar.getMessagesStorage();
                boolean z4 = this.b;
                messagesStorage.n1((ArrayList) serializable, true, false, false, 0, false, !z4 ? 1 : 0, 0L);
                cn.g3(new e08(eqaVar, this.c, (TLRPC.Message) tLObject, (ArrayList) obj2, z4, (ArrayList) obj, this.d));
                break;
        }
    }

    public /* synthetic */ qh1(eqa eqaVar, ArrayList arrayList, boolean z, boolean z2, TLRPC.Message message, ArrayList arrayList2, ArrayList arrayList3, int i) {
        this.e = eqaVar;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = message;
        this.n = arrayList2;
        this.r = arrayList3;
        this.d = i;
    }
}
