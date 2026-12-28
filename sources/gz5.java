// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d03 b;
    public final /* synthetic */ String c;

    public /* synthetic */ gz5(d03 d03Var, String str, byte b) {
        this.a = b;
        this.b = d03Var;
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
                Utilities.g.b(new gz5(this.b, this.c, b));
                break;
            default:
                d03 d03Var = this.b;
                String str = this.c;
                hz5 hz5Var = (hz5) d03Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = ki6.D0().S0(lowerCase, true, false);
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
                    while (i2 < hz5Var.n.w.size()) {
                        ex2 ex2Var = (ex2) hz5Var.n.w.get(i2);
                        String lowerCase2 = hx2.m(r5, ex2Var.i, ex2Var.j).toLowerCase();
                        String S02 = ki6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || g59.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || g59.s(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(nm.s0(ex2Var.i, ex2Var.j, str2));
                                    arrayList.add(ex2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    nm.h3(new rj4(hz5Var, arrayList, arrayList2, (byte) 29));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    hz5Var.getClass();
                    nm.h3(new rj4(hz5Var, arrayList3, arrayList4, (byte) 29));
                    break;
                }
                break;
        }
    }
}
