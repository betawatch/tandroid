// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ bx5(cx5 cx5Var, String str, byte b) {
        this.a = b;
        this.b = cx5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [of6] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String K;
        ?? r2 = 0;
        byte b = 1;
        byte b2 = 2;
        switch (this.a) {
            case 0:
                cx5 cx5Var = this.b;
                String str2 = this.c;
                cx5Var.getClass();
                ol.d3(new bx5(cx5Var, str2, b));
                break;
            case 1:
                cx5 cx5Var2 = this.b;
                String str3 = this.c;
                b1a b1aVar = cx5Var2.e;
                iw3 iw3Var = cx5Var2.n.c2;
                b1aVar.g(str3, true, iw3Var != null, true, iw3Var != null, 0L, false, 0, 0);
                uq3 uq3Var = Utilities.g;
                bx5 bx5Var = new bx5(cx5Var2, str3, (byte) 2);
                cx5Var2.h = bx5Var;
                uq3Var.c(bx5Var);
                break;
            default:
                cx5 cx5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = cx5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = of6.D0().S0(lowerCase, true, false);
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
                            str = ix2.m(r2, user.first_name, user.last_name).toLowerCase();
                            K = lhc.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            str = chat.title;
                            K = ne2.K(chat, r2);
                        }
                        String S02 = of6.D0().S0(str, true, r2);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r2;
                        int i3 = r2;
                        while (true) {
                            if (i3 < i) {
                                String str5 = strArr[i3];
                                ?? r8 = (str.startsWith(str5) || cn9.t(" ", str5, str) || (S02 != null && (S02.startsWith(str5) || cn9.t(" ", str5, S02)))) ? 1 : (K == null || !K.startsWith(str5)) ? z2 : 2;
                                if (r8 != 0) {
                                    if (r8 != 1) {
                                        arrayList3.add(ol.s0(z00.i("@", K), null, "@" + str5));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(ol.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(ol.s0(((TLRPC.Chat) tLObject).title, null, str5));
                                    }
                                    arrayList2.add(tLObject);
                                } else {
                                    z2 = r8;
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r2 = 0;
                    }
                    ol.d3(new ow5(cx5Var3, arrayList2, arrayList3, (byte) 2));
                    break;
                } else {
                    ol.d3(new ow5(cx5Var3, new ArrayList(), new ArrayList(), b2));
                    break;
                }
        }
    }
}
