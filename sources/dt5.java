// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ dt5(ry2 ry2Var, String str, byte b) {
        this.a = b;
        this.b = ry2Var;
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
                Utilities.g.c(new dt5(this.b, this.c, b));
                break;
            default:
                ry2 ry2Var = this.b;
                String str = this.c;
                et5 et5Var = (et5) ry2Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = sc6.D0().S0(lowerCase, true, false);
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
                    while (i2 < et5Var.n.w.size()) {
                        rv2 rv2Var = (rv2) et5Var.n.w.get(i2);
                        String lowerCase2 = uv2.m(r5, rv2Var.i, rv2Var.j).toLowerCase();
                        String S02 = sc6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || ck9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || ck9.t(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(gl.s0(rv2Var.i, rv2Var.j, str2));
                                    arrayList.add(rv2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    gl.d3(new of4(et5Var, arrayList, arrayList2, (byte) 29));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    et5Var.getClass();
                    gl.d3(new of4(et5Var, arrayList3, arrayList4, (byte) 29));
                    break;
                }
                break;
        }
    }
}
