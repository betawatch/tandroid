// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f03 b;
    public final /* synthetic */ String c;

    public /* synthetic */ iw5(f03 f03Var, String str, byte b) {
        this.a = b;
        this.b = f03Var;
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
                Utilities.g.b(new iw5(this.b, this.c, b));
                break;
            default:
                f03 f03Var = this.b;
                String str = this.c;
                jw5 jw5Var = (jw5) f03Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = ag6.D0().S0(lowerCase, true, false);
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
                    while (i2 < jw5Var.n.w.size()) {
                        fx2 fx2Var = (fx2) jw5Var.n.w.get(i2);
                        String lowerCase2 = ix2.m(r5, fx2Var.i, fx2Var.j).toLowerCase();
                        String S02 = ag6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || io9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || io9.s(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(pl.s0(fx2Var.i, fx2Var.j, str2));
                                    arrayList.add(fx2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    pl.e3(new ai4(jw5Var, arrayList, arrayList2, (byte) 28));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    jw5Var.getClass();
                    pl.e3(new ai4(jw5Var, arrayList3, arrayList4, (byte) 28));
                    break;
                }
                break;
        }
    }
}
