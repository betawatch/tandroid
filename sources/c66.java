// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class c66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d66 b;
    public final /* synthetic */ String c;

    public /* synthetic */ c66(d66 d66Var, String str, byte b) {
        this.a = b;
        this.b = d66Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [uo6] */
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
                d66 d66Var = this.b;
                String str2 = this.c;
                d66Var.getClass();
                cn.g3(new c66(d66Var, str2, b));
                break;
            case 1:
                d66 d66Var2 = this.b;
                String str3 = this.c;
                wca wcaVar = d66Var2.e;
                yx3 yx3Var = d66Var2.n.f2;
                wcaVar.g(str3, true, yx3Var != null, true, yx3Var != null, 0L, false, 0, 0);
                nv3 nv3Var = Utilities.g;
                c66 c66Var = new c66(d66Var2, str3, (byte) 2);
                d66Var2.h = c66Var;
                nv3Var.b(c66Var);
                break;
            default:
                d66 d66Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = d66Var3.n.X1;
                String lowerCase = str4.trim().toLowerCase();
                byte b2 = 3;
                if (lowerCase.length() != 0) {
                    String S0 = uo6.D0().S0(lowerCase, true, false);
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
                            str = h03.m(r3, user.first_name, user.last_name).toLowerCase();
                            K = lvc.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            String str5 = chat.title;
                            K = fh2.K(chat, r3);
                            str = str5;
                        }
                        String S02 = uo6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str6 = strArr[i3];
                                ?? r9 = (str.startsWith(str6) || hd9.s(" ", str6, str) || (S02 != null && (S02.startsWith(str6) || hd9.s(" ", str6, S02)))) ? 1 : (K == null || !K.startsWith(str6)) ? z2 : 2;
                                if (r9 != 0) {
                                    if (r9 != 1) {
                                        arrayList3.add(cn.s0(y50.i("@", K), null, "@" + str6));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(cn.s0(user2.first_name, user2.last_name, str6));
                                    } else {
                                        arrayList3.add(cn.s0(((TLRPC.Chat) tLObject).title, null, str6));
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
                    cn.g3(new h56((Object) d66Var3, (Object) arrayList2, (Object) arrayList3, (byte) 3));
                    break;
                } else {
                    cn.g3(new h56(d66Var3, new ArrayList(), new ArrayList(), b2));
                    break;
                }
        }
    }
}
