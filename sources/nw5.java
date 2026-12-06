// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k03 b;
    public final /* synthetic */ String c;

    public /* synthetic */ nw5(k03 k03Var, String str, byte b) {
        this.a = b;
        this.b = k03Var;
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
                Utilities.g.b(new nw5(this.b, this.c, b));
                break;
            default:
                k03 k03Var = this.b;
                String str = this.c;
                ow5 ow5Var = (ow5) k03Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = fg6.D0().S0(lowerCase, true, false);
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
                    while (i2 < ow5Var.n.w.size()) {
                        kx2 kx2Var = (kx2) ow5Var.n.w.get(i2);
                        String lowerCase2 = nx2.m(r5, kx2Var.i, kx2Var.j).toLowerCase();
                        String S02 = fg6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || to9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || to9.t(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(ul.s0(kx2Var.i, kx2Var.j, str2));
                                    arrayList.add(kx2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    ul.e3(new ei4(ow5Var, arrayList, arrayList2, (byte) 28));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ow5Var.getClass();
                    ul.e3(new ei4(ow5Var, arrayList3, arrayList4, (byte) 28));
                    break;
                }
                break;
        }
    }
}
