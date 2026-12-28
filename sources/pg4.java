// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class pg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg4 b;

    public /* synthetic */ pg4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r6 < r8) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0117 A[LOOP:1: B:81:0x010d->B:83:0x0117, LOOP_END] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        zf4 zf4Var;
        int i;
        int i2;
        byte b = this.a;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                qg4Var.b(false);
                break;
            default:
                boolean z = qg4Var.b;
                int i3 = qg4Var.a;
                int f = (z ? gj7.w1(i3).r4.v3 : gj7.w1(i3).r4.w3).f();
                ((ArrayList) qg4Var.e).clear();
                if (qg4Var.b && !((ArrayList) qg4Var.d).isEmpty()) {
                    zf4Var = (zf4) ((ArrayList) qg4Var.d).get(0);
                    if (zf4Var.j && zf4Var.T0 >= 1048576 && !zf4Var.a && zf4Var.X != 3) {
                        if (zf4Var.k) {
                            long j = zf4Var.Z;
                            int i4 = zf4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((is3) qg4Var.f).a((pg4) qg4Var.g);
                        ((is3) qg4Var.f).c((pg4) qg4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) qg4Var.d).size()) {
                            zf4 zf4Var2 = i > 0 ? (zf4) ((ArrayList) qg4Var.d).get(i - 1) : null;
                            zf4 zf4Var3 = (zf4) ((ArrayList) qg4Var.d).get(i);
                            if (zf4Var == null || zf4Var3 == zf4Var || (zf4Var3.o0 == zf4Var.o0 && eu3.b() >= 3000000)) {
                                if (i > 0 && !z2) {
                                    if (qg4Var.b && zf4Var2 != null && zf4Var2.j && zf4Var2.T0 >= 1048576 && zf4Var3.T0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && zf4Var3.T0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (zf4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) qg4Var.e).add(zf4Var3);
                                    } else if (zf4Var3.R && !zf4Var3.Y) {
                                        zf4Var3.m();
                                    }
                                    i5 = zf4Var3.T0;
                                }
                            } else if (zf4Var3.R && !zf4Var3.Y) {
                                zf4Var3.m();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) qg4Var.e).size(); i2++) {
                            ((zf4) ((ArrayList) qg4Var.e).get(i2)).r();
                        }
                        qg4Var.c = false;
                        break;
                    }
                }
                zf4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) qg4Var.d).size()) {
                }
                while (i2 < ((ArrayList) qg4Var.e).size()) {
                }
                qg4Var.c = false;
                break;
        }
    }
}
