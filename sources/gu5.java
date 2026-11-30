// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gu5(ty2 ty2Var, String str, byte b) {
        this.a = b;
        this.b = ty2Var;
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
                Utilities.g.c(new gu5(this.b, this.c, b));
                break;
            default:
                ty2 ty2Var = this.b;
                String str = this.c;
                hu5 hu5Var = (hu5) ty2Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = xd6.D0().S0(lowerCase, true, false);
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
                    while (i2 < hu5Var.n.w.size()) {
                        tv2 tv2Var = (tv2) hu5Var.n.w.get(i2);
                        String lowerCase2 = wv2.m(r5, tv2Var.i, tv2Var.j).toLowerCase();
                        String S02 = xd6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || jl9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || jl9.s(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(hl.s0(tv2Var.i, tv2Var.j, str2));
                                    arrayList.add(tv2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    hl.d3(new uf4(hu5Var, arrayList, arrayList2, (byte) 29));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    hu5Var.getClass();
                    hl.d3(new uf4(hu5Var, arrayList3, arrayList4, (byte) 29));
                    break;
                }
                break;
        }
    }
}
