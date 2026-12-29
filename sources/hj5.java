// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ hj5(jj5 jj5Var, String str, byte b) {
        this.a = b;
        this.b = jj5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [fj6] */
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
                jj5 jj5Var = this.b;
                String str2 = this.c;
                jj5Var.getClass();
                nm.h3(new hj5(jj5Var, str2, b));
                break;
            case 1:
                jj5 jj5Var2 = this.b;
                String str3 = this.c;
                q5a q5aVar = jj5Var2.f;
                lj5 lj5Var = jj5Var2.M;
                q5aVar.g(str3, true, lj5Var.S || lj5Var.T, true, false, 0L, false, 0, 0);
                js3 js3Var = Utilities.g;
                hj5 hj5Var = new hj5(jj5Var2, str3, (byte) 2);
                jj5Var2.h = hj5Var;
                js3Var.b(hj5Var);
                break;
            default:
                jj5 jj5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = jj5Var3.r;
                String lowerCase = str4.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    String S0 = fj6.D0().S0(lowerCase, true, false);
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
                        boolean z = tLObject instanceof k2d;
                        if (z) {
                            k2d k2dVar = (k2d) tLObject;
                            str = jx2.m(r3, k2dVar.first_name, k2dVar.last_name).toLowerCase();
                            K = faf.p(k2dVar);
                        } else if (tLObject instanceof bxb) {
                            bxb bxbVar = (bxb) tLObject;
                            String str5 = bxbVar.title;
                            K = qe2.K(bxbVar, r3);
                            str = str5;
                        } else {
                            i2++;
                            r3 = 0;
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
                                    } else if (tLObject instanceof bxb) {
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
                    nm.h3(new oj4(jj5Var3, arrayList2, arrayList3, (byte) 24));
                    break;
                } else {
                    nm.h3(new oj4(jj5Var3, new ArrayList(), new ArrayList(), (byte) 24));
                    break;
                }
        }
    }
}
