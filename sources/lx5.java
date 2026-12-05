// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ lx5(mx5 mx5Var, String str, byte b) {
        this.a = b;
        this.b = mx5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [ag6] */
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
                mx5 mx5Var = this.b;
                String str2 = this.c;
                mx5Var.getClass();
                pl.e3(new lx5(mx5Var, str2, b));
                break;
            case 1:
                mx5 mx5Var2 = this.b;
                String str3 = this.c;
                j2a j2aVar = mx5Var2.e;
                kw3 kw3Var = mx5Var2.n.c2;
                j2aVar.g(str3, true, kw3Var != null, true, kw3Var != null, 0L, false, 0, 0);
                vq3 vq3Var = Utilities.g;
                lx5 lx5Var = new lx5(mx5Var2, str3, (byte) 2);
                mx5Var2.h = lx5Var;
                vq3Var.b(lx5Var);
                break;
            default:
                mx5 mx5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = mx5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = ag6.D0().S0(lowerCase, true, false);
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
                            K = bjc.p(user);
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            str = chat.title;
                            K = ne2.K(chat, r2);
                        }
                        String S02 = ag6.D0().S0(str, true, r2);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r2;
                        int i3 = r2;
                        while (true) {
                            if (i3 < i) {
                                String str5 = strArr[i3];
                                ?? r8 = (str.startsWith(str5) || io9.s(" ", str5, str) || (S02 != null && (S02.startsWith(str5) || io9.s(" ", str5, S02)))) ? 1 : (K == null || !K.startsWith(str5)) ? z2 : 2;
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
                    pl.e3(new yw5(mx5Var3, arrayList2, arrayList3, (byte) 2));
                    break;
                } else {
                    pl.e3(new yw5(mx5Var3, new ArrayList(), new ArrayList(), b2));
                    break;
                }
        }
    }
}
