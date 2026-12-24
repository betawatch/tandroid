// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g33 b;
    public final /* synthetic */ String c;

    public /* synthetic */ c56(g33 g33Var, String str, byte b) {
        this.a = b;
        this.b = g33Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                Utilities.g.b(new c56(this.b, this.c, b));
                break;
            default:
                g33 g33Var = this.b;
                String str = this.c;
                d56 d56Var = (d56) g33Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = xo6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.isEmpty()) {
                        S0 = null;
                    }
                    int i = (S0 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i];
                    strArr[0] = lowerCase;
                    if (S0 != null) {
                        strArr[1] = S0;
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i2 = 0;
                    while (i2 < d56Var.n.w.size()) {
                        g03 g03Var = (g03) d56Var.n.w.get(i2);
                        String lowerCase2 = j03.m(r5, g03Var.i, g03Var.j).toLowerCase();
                        String S02 = xo6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || dg9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || dg9.t(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(cn.s0(g03Var.i, g03Var.j, str2));
                                    arrayList.add(g03Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    cn.g3(new qn4(d56Var, arrayList, arrayList2, (byte) 29));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    d56Var.getClass();
                    cn.g3(new qn4(d56Var, arrayList3, arrayList4, (byte) 29));
                    break;
                }
                break;
        }
    }
}
