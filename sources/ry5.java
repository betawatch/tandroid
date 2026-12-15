// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z03 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ry5(z03 z03Var, String str, byte b) {
        this.a = b;
        this.b = z03Var;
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
                Utilities.g.b(new ry5(this.b, this.c, b));
                break;
            default:
                z03 z03Var = this.b;
                String str = this.c;
                sy5 sy5Var = (sy5) z03Var.c;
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
                    while (i2 < sy5Var.n.w.size()) {
                        yx2 yx2Var = (yx2) sy5Var.n.w.get(i2);
                        String lowerCase2 = by2.m(r5, yx2Var.i, yx2Var.j).toLowerCase();
                        String S02 = ki6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || ss9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || ss9.s(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(bm.s0(yx2Var.i, yx2Var.j, str2));
                                    arrayList.add(yx2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    bm.f3(new pj4(sy5Var, arrayList, arrayList2, (byte) 26));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    sy5Var.getClass();
                    bm.f3(new pj4(sy5Var, arrayList3, arrayList4, (byte) 26));
                    break;
                }
                break;
        }
    }
}
