// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f03 b;
    public final /* synthetic */ String c;

    public /* synthetic */ iz5(f03 f03Var, String str, byte b) {
        this.a = b;
        this.b = f03Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                Utilities.g.b(new iz5(this.b, this.c, b));
                break;
            default:
                f03 f03Var = this.b;
                String str = this.c;
                jz5 jz5Var = (jz5) f03Var.c;
                String lowerCase = str.trim().toLowerCase();
                if (lowerCase.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    jz5Var.getClass();
                    nm.h3(new hz5(jz5Var, arrayList, arrayList2, (byte) 0));
                    break;
                } else {
                    String S0 = fj6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.isEmpty()) {
                        S0 = null;
                    }
                    int i = (S0 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i];
                    strArr[0] = lowerCase;
                    if (S0 != null) {
                        strArr[1] = S0;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < jz5Var.n.w.size(); i2++) {
                        gx2 gx2Var = (gx2) jz5Var.n.w.get(i2);
                        String lowerCase2 = jx2.m(0, gx2Var.i, gx2Var.j).toLowerCase();
                        String S02 = fj6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            if (i3 < i) {
                                String str2 = strArr[i3];
                                if (lowerCase2.startsWith(str2) || y69.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || y69.s(" ", str2, S02)))) {
                                    z = true;
                                }
                                if (z) {
                                    arrayList4.add(nm.s0(gx2Var.i, gx2Var.j, str2));
                                    arrayList3.add(gx2Var);
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    nm.h3(new hz5(jz5Var, arrayList3, arrayList4, (byte) 0));
                    break;
                }
                break;
        }
    }
}
