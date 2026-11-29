// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class bd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd4 b;

    public /* synthetic */ bd4(cd4 cd4Var, byte b) {
        this.a = b;
        this.b = cd4Var;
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
        kc4 kc4Var;
        int i;
        int i2;
        byte b = this.a;
        cd4 cd4Var = this.b;
        switch (b) {
            case 0:
                cd4Var.b(false);
                break;
            default:
                boolean z = cd4Var.b;
                int i3 = cd4Var.a;
                int f = (z ? ye7.t1(i3).m4.n3 : ye7.t1(i3).m4.o3).f();
                ((ArrayList) cd4Var.e).clear();
                if (cd4Var.b && !((ArrayList) cd4Var.d).isEmpty()) {
                    kc4Var = (kc4) ((ArrayList) cd4Var.d).get(0);
                    if (kc4Var.j && kc4Var.W0 >= 1048576 && !kc4Var.a && kc4Var.Y != 3) {
                        if (kc4Var.k) {
                            long j = kc4Var.a0;
                            int i4 = kc4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((aq3) cd4Var.f).a((bd4) cd4Var.g);
                        ((aq3) cd4Var.f).d((bd4) cd4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) cd4Var.d).size()) {
                            kc4 kc4Var2 = i > 0 ? (kc4) ((ArrayList) cd4Var.d).get(i - 1) : null;
                            kc4 kc4Var3 = (kc4) ((ArrayList) cd4Var.d).get(i);
                            if (kc4Var == null || kc4Var3 == kc4Var || (kc4Var3.p0 == kc4Var.p0 && wr3.d())) {
                                if (i > 0 && !z2) {
                                    if (cd4Var.b && kc4Var2 != null && kc4Var2.j && kc4Var2.W0 >= 1048576 && kc4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && kc4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (kc4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) cd4Var.e).add(kc4Var3);
                                    } else if (kc4Var3.S && !kc4Var3.Z) {
                                        kc4Var3.j();
                                    }
                                    i5 = kc4Var3.W0;
                                }
                            } else if (kc4Var3.S && !kc4Var3.Z) {
                                kc4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) cd4Var.e).size(); i2++) {
                            ((kc4) ((ArrayList) cd4Var.e).get(i2)).p();
                        }
                        cd4Var.c = false;
                        break;
                    }
                }
                kc4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) cd4Var.d).size()) {
                }
                while (i2 < ((ArrayList) cd4Var.e).size()) {
                }
                cd4Var.c = false;
                break;
        }
    }
}
