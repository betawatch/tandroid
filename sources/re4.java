// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class re4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ se4 b;

    public /* synthetic */ re4(se4 se4Var, byte b) {
        this.a = b;
        this.b = se4Var;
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
        ae4 ae4Var;
        int i;
        int i2;
        byte b = this.a;
        se4 se4Var = this.b;
        switch (b) {
            case 0:
                se4Var.b(false);
                break;
            default:
                boolean z = se4Var.b;
                int i3 = se4Var.a;
                int f = (z ? zg7.s1(i3).l4.o3 : zg7.s1(i3).l4.p3).f();
                ((ArrayList) se4Var.e).clear();
                if (se4Var.b && !((ArrayList) se4Var.d).isEmpty()) {
                    ae4Var = (ae4) ((ArrayList) se4Var.d).get(0);
                    if (ae4Var.j && ae4Var.W0 >= 1048576 && !ae4Var.a && ae4Var.Y != 3) {
                        if (ae4Var.k) {
                            long j = ae4Var.a0;
                            int i4 = ae4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((uq3) se4Var.f).a((re4) se4Var.g);
                        ((uq3) se4Var.f).d((re4) se4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) se4Var.d).size()) {
                            ae4 ae4Var2 = i > 0 ? (ae4) ((ArrayList) se4Var.d).get(i - 1) : null;
                            ae4 ae4Var3 = (ae4) ((ArrayList) se4Var.d).get(i);
                            if (ae4Var == null || ae4Var3 == ae4Var || (ae4Var3.p0 == ae4Var.p0 && qs3.d())) {
                                if (i > 0 && !z2) {
                                    if (se4Var.b && ae4Var2 != null && ae4Var2.j && ae4Var2.W0 >= 1048576 && ae4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && ae4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (ae4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) se4Var.e).add(ae4Var3);
                                    } else if (ae4Var3.S && !ae4Var3.Z) {
                                        ae4Var3.j();
                                    }
                                    i5 = ae4Var3.W0;
                                }
                            } else if (ae4Var3.S && !ae4Var3.Z) {
                                ae4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) se4Var.e).size(); i2++) {
                            ((ae4) ((ArrayList) se4Var.e).get(i2)).p();
                        }
                        se4Var.c = false;
                        break;
                    }
                }
                ae4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) se4Var.d).size()) {
                }
                while (i2 < ((ArrayList) se4Var.e).size()) {
                }
                se4Var.c = false;
                break;
        }
    }
}
