// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ bv5(cv5 cv5Var, String str, byte b) {
        this.a = b;
        this.b = cv5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [nd6] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // java.lang.Runnable
    public final void run() {
        String K;
        String str;
        ?? r3 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                cv5 cv5Var = this.b;
                String str2 = this.c;
                cv5Var.getClass();
                hm.c3(new bv5(cv5Var, str2, b));
                break;
            case 1:
                cv5 cv5Var2 = this.b;
                String str3 = this.c;
                ky9 ky9Var = cv5Var2.e;
                ks3 ks3Var = cv5Var2.n.g2;
                ky9Var.g(str3, true, ks3Var != null, true, ks3Var != null, 0L, false, 0, 0);
                aq3 aq3Var = Utilities.g;
                bv5 bv5Var = new bv5(cv5Var2, str3, (byte) 2);
                cv5Var2.h = bv5Var;
                aq3Var.c(bv5Var);
                break;
            default:
                cv5 cv5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = cv5Var3.n.Y1;
                String lowerCase = str4.trim().toLowerCase();
                byte b2 = 3;
                if (lowerCase.length() != 0) {
                    String S0 = nd6.D0().S0(lowerCase, true, false);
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
                            str = rw2.m(r3, user.first_name, user.last_name).toLowerCase();
                            K = nec.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            String str5 = chat.title;
                            K = de2.K(chat, r3);
                            str = str5;
                        }
                        String S02 = nd6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str6 = strArr[i3];
                                ?? r9 = (str.startsWith(str6) || mk9.t(" ", str6, str) || (S02 != null && (S02.startsWith(str6) || mk9.t(" ", str6, S02)))) ? 1 : (K == null || !K.startsWith(str6)) ? z2 : 2;
                                if (r9 != 0) {
                                    if (r9 != 1) {
                                        arrayList3.add(hm.r0(b10.i("@", K), null, "@" + str6));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(hm.r0(user2.first_name, user2.last_name, str6));
                                    } else {
                                        arrayList3.add(hm.r0(((TLRPC.Chat) tLObject).title, null, str6));
                                    }
                                    arrayList2.add(tLObject);
                                } else {
                                    z2 = r9;
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r3 = 0;
                    }
                    hm.c3(new gu5((Object) cv5Var3, (Object) arrayList2, (Object) arrayList3, (byte) 3));
                    break;
                } else {
                    hm.c3(new gu5(cv5Var3, new ArrayList(), new ArrayList(), b2));
                    break;
                }
        }
    }
}
