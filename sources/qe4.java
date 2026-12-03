// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class qe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re4 b;

    public /* synthetic */ qe4(re4 re4Var, byte b) {
        this.a = b;
        this.b = re4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r6 < r8) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0111 A[LOOP:1: B:81:0x0107->B:83:0x0111, LOOP_END] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        zd4 zd4Var;
        int i;
        int i2;
        byte b = this.a;
        re4 re4Var = this.b;
        switch (b) {
            case 0:
                re4Var.b(false);
                break;
            default:
                boolean z = re4Var.b;
                int i3 = re4Var.a;
                int f = (z ? yg7.s1(i3).l4.p3 : yg7.s1(i3).l4.q3).f();
                ((ArrayList) re4Var.e).clear();
                if (re4Var.b && !((ArrayList) re4Var.d).isEmpty()) {
                    zd4Var = (zd4) ((ArrayList) re4Var.d).get(0);
                    if (zd4Var.j && zd4Var.W0 >= 1048576 && !zd4Var.a && zd4Var.Y != 3) {
                        if (zd4Var.k) {
                            long j = zd4Var.a0;
                            int i4 = zd4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((uq3) re4Var.f).a((qe4) re4Var.g);
                        ((uq3) re4Var.f).d((qe4) re4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) re4Var.d).size()) {
                            zd4 zd4Var2 = i > 0 ? (zd4) ((ArrayList) re4Var.d).get(i - 1) : null;
                            zd4 zd4Var3 = (zd4) ((ArrayList) re4Var.d).get(i);
                            if (zd4Var == null || zd4Var3 == zd4Var || (zd4Var3.p0 == zd4Var.p0 && qs3.d())) {
                                if (i > 0 && !z2) {
                                    if (re4Var.b && zd4Var2 != null && zd4Var2.j && zd4Var2.W0 >= 1048576 && zd4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && zd4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (zd4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) re4Var.e).add(zd4Var3);
                                    } else if (zd4Var3.S && !zd4Var3.Z) {
                                        zd4Var3.j();
                                    }
                                    i5 = zd4Var3.W0;
                                }
                            } else if (zd4Var3.S && !zd4Var3.Z) {
                                zd4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) re4Var.e).size(); i2++) {
                            ((zd4) ((ArrayList) re4Var.e).get(i2)).p();
                        }
                        re4Var.c = false;
                        break;
                    }
                }
                zd4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) re4Var.d).size()) {
                }
                while (i2 < ((ArrayList) re4Var.e).size()) {
                }
                re4Var.c = false;
                break;
        }
    }
}
