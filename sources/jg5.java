// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jg5(lg5 lg5Var, String str, byte b) {
        this.a = b;
        this.b = lg5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [qf6] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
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
                lg5 lg5Var = this.b;
                String str2 = this.c;
                lg5Var.getClass();
                pl.e3(new jg5(lg5Var, str2, b));
                break;
            case 1:
                lg5 lg5Var2 = this.b;
                String str3 = this.c;
                c1a c1aVar = lg5Var2.f;
                ng5 ng5Var = lg5Var2.J;
                c1aVar.g(str3, true, ng5Var.P || ng5Var.Q, true, false, 0L, false, 0, 0);
                vq3 vq3Var = Utilities.g;
                jg5 jg5Var = new jg5(lg5Var2, str3, (byte) 2);
                lg5Var2.h = jg5Var;
                vq3Var.b(jg5Var);
                break;
            default:
                lg5 lg5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = lg5Var3.r;
                String lowerCase = str4.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    String S0 = qf6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.isEmpty()) {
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
                            str = jx2.m(r3, user.first_name, user.last_name).toLowerCase();
                            K = mhc.p(user);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            String str5 = chat.title;
                            K = oe2.K(chat, r3);
                            str = str5;
                        } else {
                            i2++;
                            r3 = 0;
                        }
                        String S02 = qf6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str6 = strArr[i3];
                                ?? r9 = (str.startsWith(str6) || ep9.s(" ", str6, str) || (S02 != null && (S02.startsWith(str6) || ep9.s(" ", str6, S02)))) ? 1 : (K == null || !K.startsWith(str6)) ? z2 : 2;
                                if (r9 != 0) {
                                    if (r9 != 1) {
                                        arrayList3.add(pl.s0(a10.i("@", K), null, "@" + str6));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(pl.s0(user2.first_name, user2.last_name, str6));
                                    } else if (tLObject instanceof TLRPC.Chat) {
                                        arrayList3.add(pl.s0(((TLRPC.Chat) tLObject).title, null, str6));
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
                    pl.e3(new ph4(lg5Var3, arrayList2, arrayList3, (byte) 23));
                    break;
                } else {
                    pl.e3(new ph4(lg5Var3, new ArrayList(), new ArrayList(), (byte) 23));
                    break;
                }
        }
    }
}
