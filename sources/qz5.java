// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qz5(sz5 sz5Var, String str, byte b) {
        this.a = b;
        this.b = sz5Var;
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
                sz5 sz5Var = this.b;
                String str2 = this.c;
                sz5Var.getClass();
                bm.f3(new qz5(sz5Var, str2, b));
                break;
            case 1:
                sz5 sz5Var2 = this.b;
                String str3 = this.c;
                p4a p4aVar = sz5Var2.e;
                gx3 gx3Var = sz5Var2.n.c2;
                p4aVar.g(str3, true, gx3Var != null, true, gx3Var != null, 0L, false, 0, 0);
                sr3 sr3Var = Utilities.g;
                qz5 qz5Var = new qz5(sz5Var2, str3, (byte) 2);
                sz5Var2.h = qz5Var;
                sr3Var.b(qz5Var);
                break;
            default:
                sz5 sz5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = sz5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = hi6.D0().S0(lowerCase, true, false);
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
                            K = rlc.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            str = chat.title;
                            K = bf2.K(chat, r4);
                        }
                        String S02 = hi6.D0().S0(str, true, r4);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r4;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str5 = strArr[i3];
                                int i5 = (str.startsWith(str5) || ps9.s(" ", str5, str) || (S02 != null && (S02.startsWith(str5) || ps9.s(" ", str5, S02)))) ? 1 : (K == null || !K.startsWith(str5)) ? i4 : 2;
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
                    bm.f3(new rz5(sz5Var3, arrayList2, arrayList3, (byte) 0));
                    break;
                } else {
                    bm.f3(new rz5(sz5Var3, new ArrayList(), new ArrayList(), objArr == true ? 1 : 0));
                    break;
                }
        }
    }
}
