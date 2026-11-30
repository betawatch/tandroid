// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hu5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gu5(hu5 hu5Var, String str, byte b) {
        this.a = b;
        this.b = hu5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [sc6] */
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
                hu5 hu5Var = this.b;
                String str2 = this.c;
                hu5Var.getClass();
                gl.d3(new gu5(hu5Var, str2, b));
                break;
            case 1:
                hu5 hu5Var2 = this.b;
                String str3 = this.c;
                cy9 cy9Var = hu5Var2.e;
                ou3 ou3Var = hu5Var2.n.g2;
                cy9Var.g(str3, true, ou3Var != null, true, ou3Var != null, 0L, false, 0, 0);
                dp3 dp3Var = Utilities.g;
                gu5 gu5Var = new gu5(hu5Var2, str3, (byte) 2);
                hu5Var2.h = gu5Var;
                dp3Var.c(gu5Var);
                break;
            default:
                hu5 hu5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = hu5Var3.n.Y1;
                String lowerCase = str4.trim().toLowerCase();
                byte b2 = 3;
                if (lowerCase.length() != 0) {
                    String S0 = sc6.D0().S0(lowerCase, true, false);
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
                            str = uv2.m(r3, user.first_name, user.last_name).toLowerCase();
                            K = cec.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            String str5 = chat.title;
                            K = fd2.K(chat, r3);
                            str = str5;
                        }
                        String S02 = sc6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str6 = strArr[i3];
                                ?? r9 = (str.startsWith(str6) || ck9.t(" ", str6, str) || (S02 != null && (S02.startsWith(str6) || ck9.t(" ", str6, S02)))) ? 1 : (K == null || !K.startsWith(str6)) ? z2 : 2;
                                if (r9 != 0) {
                                    if (r9 != 1) {
                                        arrayList3.add(gl.s0(b00.i("@", K), null, "@" + str6));
                                    } else if (z) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(gl.s0(user2.first_name, user2.last_name, str6));
                                    } else {
                                        arrayList3.add(gl.s0(((TLRPC.Chat) tLObject).title, null, str6));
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
                    gl.d3(new lt5((Object) hu5Var3, (Object) arrayList2, (Object) arrayList3, (byte) 3));
                    break;
                } else {
                    gl.d3(new lt5(hu5Var3, new ArrayList(), new ArrayList(), b2));
                    break;
                }
        }
    }
}
