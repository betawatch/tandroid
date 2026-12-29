// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class h06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f42 b;
    public final /* synthetic */ String c;

    public /* synthetic */ h06(f42 f42Var, String str, byte b) {
        this.a = b;
        this.b = f42Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [fj6] */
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
                f42 f42Var = this.b;
                String str2 = this.c;
                f42Var.getClass();
                nm.h3(new h06(f42Var, str2, b));
                break;
            case 1:
                f42 f42Var2 = this.b;
                String str3 = this.c;
                q5a q5aVar = (q5a) f42Var2.h;
                uu3 uu3Var = ((l06) f42Var2.r).f2;
                q5aVar.g(str3, true, uu3Var != null, true, uu3Var != null, 0L, false, 0, 0);
                js3 js3Var = Utilities.g;
                h06 h06Var = new h06(f42Var2, str3, (byte) 2);
                f42Var2.n = h06Var;
                js3Var.b(h06Var);
                break;
            default:
                f42 f42Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = ((l06) f42Var3.r).X1;
                String lowerCase = str4.trim().toLowerCase();
                byte b2 = 4;
                if (lowerCase.length() != 0) {
                    String S0 = fj6.D0().S0(lowerCase, true, false);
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
                        boolean z = tLObject instanceof k2d;
                        if (z) {
                            k2d k2dVar = (k2d) tLObject;
                            str = jx2.m(r3, k2dVar.first_name, k2dVar.last_name).toLowerCase();
                            K = faf.p(k2dVar);
                        } else {
                            bxb bxbVar = (bxb) tLObject;
                            String str5 = bxbVar.title;
                            K = qe2.K(bxbVar, r3);
                            str = str5;
                        }
                        String S02 = fj6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str6 = strArr[i3];
                                ?? r9 = (str.startsWith(str6) || y69.s(" ", str6, str) || (S02 != null && (S02.startsWith(str6) || y69.s(" ", str6, S02)))) ? 1 : (K == null || !K.startsWith(str6)) ? z2 : 2;
                                if (r9 != 0) {
                                    if (r9 != 1) {
                                        arrayList3.add(nm.s0(h50.i("@", K), null, "@" + str6));
                                    } else if (z) {
                                        k2d k2dVar2 = (k2d) tLObject;
                                        arrayList3.add(nm.s0(k2dVar2.first_name, k2dVar2.last_name, str6));
                                    } else {
                                        arrayList3.add(nm.s0(((bxb) tLObject).title, null, str6));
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
                    nm.h3(new hz5(f42Var3, arrayList2, arrayList3, (byte) 4));
                    break;
                } else {
                    nm.h3(new hz5(f42Var3, new ArrayList(), new ArrayList(), b2));
                    break;
                }
        }
    }
}
