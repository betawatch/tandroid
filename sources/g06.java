// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e42 b;
    public final /* synthetic */ String c;

    public /* synthetic */ g06(e42 e42Var, String str, byte b) {
        this.a = b;
        this.b = e42Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [ki6] */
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
                e42 e42Var = this.b;
                String str2 = this.c;
                e42Var.getClass();
                nm.h3(new g06(e42Var, str2, b));
                break;
            case 1:
                e42 e42Var2 = this.b;
                String str3 = this.c;
                v3a v3aVar = (v3a) e42Var2.h;
                tu3 tu3Var = ((k06) e42Var2.r).f2;
                v3aVar.g(str3, true, tu3Var != null, true, tu3Var != null, 0L, false, 0, 0);
                is3 is3Var = Utilities.g;
                g06 g06Var = new g06(e42Var2, str3, (byte) 2);
                e42Var2.n = g06Var;
                is3Var.b(g06Var);
                break;
            default:
                e42 e42Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = ((k06) e42Var3.r).X1;
                String lowerCase = str4.trim().toLowerCase();
                byte b2 = 3;
                if (lowerCase.length() != 0) {
                    String S0 = ki6.D0().S0(lowerCase, true, false);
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
                        boolean z = tLObject instanceof qzc;
                        if (z) {
                            qzc qzcVar = (qzc) tLObject;
                            str = hx2.m(r3, qzcVar.first_name, qzcVar.last_name).toLowerCase();
                            K = n6f.p(qzcVar);
                        } else {
                            tub tubVar = (tub) tLObject;
                            String str5 = tubVar.title;
                            K = pe2.K(tubVar, r3);
                            str = str5;
                        }
                        String S02 = ki6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str6 = strArr[i3];
                                ?? r9 = (str.startsWith(str6) || g59.s(" ", str6, str) || (S02 != null && (S02.startsWith(str6) || g59.s(" ", str6, S02)))) ? 1 : (K == null || !K.startsWith(str6)) ? z2 : 2;
                                if (r9 != 0) {
                                    if (r9 != 1) {
                                        arrayList3.add(nm.s0(h50.i("@", K), null, "@" + str6));
                                    } else if (z) {
                                        qzc qzcVar2 = (qzc) tLObject;
                                        arrayList3.add(nm.s0(qzcVar2.first_name, qzcVar2.last_name, str6));
                                    } else {
                                        arrayList3.add(nm.s0(((tub) tLObject).title, null, str6));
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
                    nm.h3(new oz5((Object) e42Var3, (Object) arrayList2, (Object) arrayList3, (byte) 3));
                    break;
                } else {
                    nm.h3(new oz5(e42Var3, new ArrayList(), new ArrayList(), b2));
                    break;
                }
        }
    }
}
