// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e23 b;
    public final /* synthetic */ String c;

    public /* synthetic */ u36(e23 e23Var, String str, byte b) {
        this.a = b;
        this.b = e23Var;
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
                Utilities.g.b(new u36(this.b, this.c, b));
                break;
            default:
                e23 e23Var = this.b;
                String str = this.c;
                v36 v36Var = (v36) e23Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = on6.D0().S0(lowerCase, true, false);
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
                    while (i2 < v36Var.n.w.size()) {
                        dz2 dz2Var = (dz2) v36Var.n.w.get(i2);
                        String lowerCase2 = gz2.m(r5, dz2Var.i, dz2Var.j).toLowerCase();
                        String S02 = on6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || le9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || le9.t(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(cm.s0(dz2Var.i, dz2Var.j, str2));
                                    arrayList.add(dz2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    cm.f3(new dn4(v36Var, arrayList, arrayList2, (byte) 27));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    v36Var.getClass();
                    cm.f3(new dn4(v36Var, arrayList3, arrayList4, (byte) 27));
                    break;
                }
                break;
        }
    }
}
