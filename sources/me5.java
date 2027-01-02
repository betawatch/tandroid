// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class me5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oe5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ me5(oe5 oe5Var, String str, byte b) {
        this.a = b;
        this.b = oe5Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [md6] */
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
                oe5 oe5Var = this.b;
                String str2 = this.c;
                oe5Var.getClass();
                pm.h3(new me5(oe5Var, str2, b));
                break;
            case 1:
                oe5 oe5Var2 = this.b;
                String str3 = this.c;
                jv9 jv9Var = oe5Var2.f;
                qe5 qe5Var = oe5Var2.M;
                jv9Var.g(str3, true, qe5Var.S || qe5Var.T, true, false, 0L, false, 0, 0);
                kp3 kp3Var = Utilities.g;
                me5 me5Var = new me5(oe5Var2, str3, (byte) 2);
                oe5Var2.h = me5Var;
                kp3Var.b(me5Var);
                break;
            default:
                oe5 oe5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = oe5Var3.r;
                String lowerCase = str4.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    String S0 = md6.D0().S0(lowerCase, true, false);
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
                        boolean z = tLObject instanceof w8d;
                        if (z) {
                            w8d w8dVar = (w8d) tLObject;
                            str = wu2.m(r3, w8dVar.first_name, w8dVar.last_name).toLowerCase();
                            K = hif.p(w8dVar);
                        } else if (tLObject instanceof jlb) {
                            jlb jlbVar = (jlb) tLObject;
                            String str5 = jlbVar.title;
                            K = lc2.K(r3, jlbVar);
                            str = str5;
                        } else {
                            i2++;
                            r3 = 0;
                        }
                        String S02 = md6.D0().S0(str, true, r3);
                        if (str.equals(S02)) {
                            S02 = null;
                        }
                        boolean z2 = r3;
                        int i3 = r3;
                        while (true) {
                            if (i3 < i) {
                                String str6 = strArr[i3];
                                ?? r9 = (str.startsWith(str6) || sr2.A(" ", str6, str) || (S02 != null && (S02.startsWith(str6) || sr2.A(" ", str6, S02)))) ? 1 : (K == null || !K.startsWith(str6)) ? z2 : 2;
                                if (r9 != 0) {
                                    if (r9 != 1) {
                                        arrayList3.add(pm.s0(b50.i("@", K), null, "@" + str6));
                                    } else if (z) {
                                        w8d w8dVar2 = (w8d) tLObject;
                                        arrayList3.add(pm.s0(w8dVar2.first_name, w8dVar2.last_name, str6));
                                    } else if (tLObject instanceof jlb) {
                                        arrayList3.add(pm.s0(((jlb) tLObject).title, null, str6));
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
                    pm.h3(new pf4(oe5Var3, arrayList2, arrayList3, (byte) 24));
                    break;
                } else {
                    pm.h3(new pf4(oe5Var3, new ArrayList(), new ArrayList(), (byte) 24));
                    break;
                }
        }
    }
}
