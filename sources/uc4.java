// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class uc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc4 b;

    public /* synthetic */ uc4(vc4 vc4Var, byte b) {
        this.a = b;
        this.b = vc4Var;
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
        dc4 dc4Var;
        int i;
        int i2;
        byte b = this.a;
        vc4 vc4Var = this.b;
        switch (b) {
            case 0:
                vc4Var.b(false);
                break;
            default:
                boolean z = vc4Var.b;
                int i3 = vc4Var.a;
                int f = (z ? ce7.s1(i3).l4.n3 : ce7.s1(i3).l4.o3).f();
                ((ArrayList) vc4Var.e).clear();
                if (vc4Var.b && !((ArrayList) vc4Var.d).isEmpty()) {
                    dc4Var = (dc4) ((ArrayList) vc4Var.d).get(0);
                    if (dc4Var.j && dc4Var.W0 >= 1048576 && !dc4Var.a && dc4Var.Y != 3) {
                        if (dc4Var.k) {
                            long j = dc4Var.a0;
                            int i4 = dc4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((dp3) vc4Var.f).a((uc4) vc4Var.g);
                        ((dp3) vc4Var.f).d((uc4) vc4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) vc4Var.d).size()) {
                            dc4 dc4Var2 = i > 0 ? (dc4) ((ArrayList) vc4Var.d).get(i - 1) : null;
                            dc4 dc4Var3 = (dc4) ((ArrayList) vc4Var.d).get(i);
                            if (dc4Var == null || dc4Var3 == dc4Var || (dc4Var3.p0 == dc4Var.p0 && zq3.d())) {
                                if (i > 0 && !z2) {
                                    if (vc4Var.b && dc4Var2 != null && dc4Var2.j && dc4Var2.W0 >= 1048576 && dc4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && dc4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (dc4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) vc4Var.e).add(dc4Var3);
                                    } else if (dc4Var3.S && !dc4Var3.Z) {
                                        dc4Var3.j();
                                    }
                                    i5 = dc4Var3.W0;
                                }
                            } else if (dc4Var3.S && !dc4Var3.Z) {
                                dc4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) vc4Var.e).size(); i2++) {
                            ((dc4) ((ArrayList) vc4Var.e).get(i2)).p();
                        }
                        vc4Var.c = false;
                        break;
                    }
                }
                dc4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) vc4Var.d).size()) {
                }
                while (i2 < ((ArrayList) vc4Var.e).size()) {
                }
                vc4Var.c = false;
                break;
        }
    }
}
