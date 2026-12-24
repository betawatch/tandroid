// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w03 b;
    public final /* synthetic */ String c;

    public /* synthetic */ cz5(w03 w03Var, String str, byte b) {
        this.a = b;
        this.b = w03Var;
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
                Utilities.g.b(new cz5(this.b, this.c, b));
                break;
            default:
                w03 w03Var = this.b;
                String str = this.c;
                dz5 dz5Var = (dz5) w03Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = wi6.D0().S0(lowerCase, true, false);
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
                    while (i2 < dz5Var.n.w.size()) {
                        vx2 vx2Var = (vx2) dz5Var.n.w.get(i2);
                        String lowerCase2 = yx2.m(r5, vx2Var.i, vx2Var.j).toLowerCase();
                        String S02 = wi6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || nu9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || nu9.t(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(bm.s0(vx2Var.i, vx2Var.j, str2));
                                    arrayList.add(vx2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    bm.g3(new ui4(dz5Var, arrayList, arrayList2, (byte) 28));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    dz5Var.getClass();
                    bm.g3(new ui4(dz5Var, arrayList3, arrayList4, (byte) 28));
                    break;
                }
                break;
        }
    }
}
