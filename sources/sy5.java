// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ sy5(uy5 uy5Var, String str, byte b) {
        this.a = b;
        this.b = uy5Var;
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
                uy5 uy5Var = this.b;
                String str2 = this.c;
                uy5Var.getClass();
                am.f3(new sy5(uy5Var, str2, b));
                break;
            case 1:
                uy5 uy5Var2 = this.b;
                String str3 = this.c;
                g3a g3aVar = uy5Var2.e;
                lw3 lw3Var = uy5Var2.n.c2;
                g3aVar.g(str3, true, lw3Var != null, true, lw3Var != null, 0L, false, 0, 0);
                cr3 cr3Var = Utilities.g;
                sy5 sy5Var = new sy5(uy5Var2, str3, (byte) 2);
                uy5Var2.h = sy5Var;
                cr3Var.b(sy5Var);
                break;
            default:
                uy5 uy5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = uy5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = jh6.D0().S0(lowerCase, true, false);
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
                            str = px2.m(r4, user.first_name, user.last_name).toLowerCase();
                            K = rjc.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            str = chat.title;
                            K = ve2.K(chat, r4);
                        }
                        String S02 = jh6.D0().S0(str, true, r4);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r4;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str5 = strArr[i3];
                                int i5 = (str.startsWith(str5) || gp9.t(" ", str5, str) || (S02 != null && (S02.startsWith(str5) || gp9.t(" ", str5, S02)))) ? 1 : (K == null || !K.startsWith(str5)) ? i4 : 2;
                                if (i5 != 0) {
                                    if (i5 != 1) {
                                        arrayList3.add(am.s0(j10.i("@", K), null, "@" + str5));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(am.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(am.s0(((TLRPC.Chat) tLObject).title, null, str5));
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
                    am.f3(new ty5(uy5Var3, arrayList2, arrayList3, (byte) 0));
                    break;
                } else {
                    am.f3(new ty5(uy5Var3, new ArrayList(), new ArrayList(), objArr == true ? 1 : 0));
                    break;
                }
        }
    }
}
