// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ dx5(ex5 ex5Var, String str, byte b) {
        this.a = b;
        this.b = ex5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [qf6] */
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
                ex5 ex5Var = this.b;
                String str2 = this.c;
                ex5Var.getClass();
                pl.e3(new dx5(ex5Var, str2, b));
                break;
            case 1:
                ex5 ex5Var2 = this.b;
                String str3 = this.c;
                c1a c1aVar = ex5Var2.e;
                jw3 jw3Var = ex5Var2.n.c2;
                c1aVar.g(str3, true, jw3Var != null, true, jw3Var != null, 0L, false, 0, 0);
                vq3 vq3Var = Utilities.g;
                dx5 dx5Var = new dx5(ex5Var2, str3, (byte) 2);
                ex5Var2.h = dx5Var;
                vq3Var.b(dx5Var);
                break;
            default:
                ex5 ex5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = ex5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = qf6.D0().S0(lowerCase, true, false);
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
                            str = jx2.m(r2, user.first_name, user.last_name).toLowerCase();
                            K = mhc.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            str = chat.title;
                            K = oe2.K(chat, r2);
                        }
                        String S02 = qf6.D0().S0(str, true, r2);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r2;
                        int i3 = r2;
                        while (true) {
                            if (i3 < i) {
                                String str5 = strArr[i3];
                                ?? r8 = (str.startsWith(str5) || ep9.s(" ", str5, str) || (S02 != null && (S02.startsWith(str5) || ep9.s(" ", str5, S02)))) ? 1 : (K == null || !K.startsWith(str5)) ? z2 : 2;
                                if (r8 != 0) {
                                    if (r8 != 1) {
                                        arrayList3.add(pl.s0(a10.i("@", K), null, "@" + str5));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(pl.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(pl.s0(((TLRPC.Chat) tLObject).title, null, str5));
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
                    pl.e3(new qw5(ex5Var3, arrayList2, arrayList3, (byte) 2));
                    break;
                } else {
                    pl.e3(new qw5(ex5Var3, new ArrayList(), new ArrayList(), b2));
                    break;
                }
        }
    }
}
