// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ oz5(qz5 qz5Var, String str, byte b) {
        this.a = b;
        this.b = qz5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String K;
        byte b = 1;
        ?? r4 = 0;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                qz5 qz5Var = this.b;
                String str2 = this.c;
                qz5Var.getClass();
                bm.f3(new oz5(qz5Var, str2, b));
                break;
            case 1:
                qz5 qz5Var2 = this.b;
                String str3 = this.c;
                m4a m4aVar = qz5Var2.e;
                ex3 ex3Var = qz5Var2.n.c2;
                m4aVar.g(str3, true, ex3Var != null, true, ex3Var != null, 0L, false, 0, 0);
                qr3 qr3Var = Utilities.g;
                oz5 oz5Var = new oz5(qz5Var2, str3, (byte) 2);
                qz5Var2.h = oz5Var;
                qr3Var.b(oz5Var);
                break;
            default:
                qz5 qz5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = qz5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = fi6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i = (S0 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i];
                    strArr[0] = lowerCase;
                    if (S0 != null) {
                        strArr[1] = S0;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        TLObject tLObject = (TLObject) arrayList.get(i2);
                        boolean z = tLObject instanceof TLRPC.User;
                        if (z) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            str = by2.m(r4, user.first_name, user.last_name).toLowerCase();
                            K = klc.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            str = chat.title;
                            K = bf2.K(chat, r4);
                        }
                        String S02 = fi6.D0().S0(str, true, r4);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r4;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str5 = strArr[i3];
                                int i5 = (str.startsWith(str5) || ms9.s(" ", str5, str) || (S02 != null && (S02.startsWith(str5) || ms9.s(" ", str5, S02)))) ? 1 : (K == null || !K.startsWith(str5)) ? i4 : 2;
                                if (i5 != 0) {
                                    if (i5 != 1) {
                                        arrayList3.add(bm.s0(o40.j("@", K), null, "@" + str5));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(bm.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(bm.s0(((TLRPC.Chat) tLObject).title, null, str5));
                                    }
                                    arrayList2.add(tLObject);
                                } else {
                                    i3++;
                                    i4 = i5;
                                }
                            }
                        }
                        i2++;
                        r4 = 0;
                    }
                    bm.f3(new pz5(qz5Var3, arrayList2, arrayList3, (byte) 0));
                    break;
                } else {
                    bm.f3(new pz5(qz5Var3, new ArrayList(), new ArrayList(), objArr == true ? 1 : 0));
                    break;
                }
        }
    }
}
