// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x23 b;
    public final /* synthetic */ String c;

    public /* synthetic */ s46(x23 x23Var, String str, byte b) {
        this.a = b;
        this.b = x23Var;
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
                Utilities.g.b(new s46(this.b, this.c, b));
                break;
            default:
                x23 x23Var = this.b;
                String str = this.c;
                t46 t46Var = (t46) x23Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (!lowerCase.isEmpty()) {
                    ?? r5 = 0;
                    String S0 = oo6.D0().S0(lowerCase, true, false);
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
                    while (i2 < t46Var.n.w.size()) {
                        xz2 xz2Var = (xz2) t46Var.n.w.get(i2);
                        String lowerCase2 = a03.m(r5, xz2Var.i, xz2Var.j).toLowerCase();
                        String S02 = oo6.D0().S0(lowerCase2, true, r5);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = r5;
                        int i4 = i3;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || dd9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || dd9.s(" ", str2, S02)))) {
                                    i4 = 1;
                                }
                                if (i4 != 0) {
                                    arrayList2.add(an.s0(xz2Var.i, xz2Var.j, str2));
                                    arrayList.add(xz2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                        i2++;
                        r5 = 0;
                    }
                    an.h3(new in4(t46Var, arrayList, arrayList2, (byte) 29));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    t46Var.getClass();
                    an.h3(new in4(t46Var, arrayList3, arrayList4, (byte) 29));
                    break;
                }
                break;
        }
    }
}
