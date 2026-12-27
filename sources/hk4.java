// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class hk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik4 b;

    public /* synthetic */ hk4(ik4 ik4Var, byte b) {
        this.a = b;
        this.b = ik4Var;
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
        qj4 qj4Var;
        int i;
        int i2;
        byte b = this.a;
        ik4 ik4Var = this.b;
        switch (b) {
            case 0:
                ik4Var.b(false);
                break;
            default:
                boolean z = ik4Var.b;
                int i3 = ik4Var.a;
                int f = (z ? wp7.w1(i3).r4.v3 : wp7.w1(i3).r4.w3).f();
                ((ArrayList) ik4Var.e).clear();
                if (ik4Var.b && !((ArrayList) ik4Var.d).isEmpty()) {
                    qj4Var = (qj4) ((ArrayList) ik4Var.d).get(0);
                    if (qj4Var.j && qj4Var.X0 >= 1048576 && !qj4Var.a && qj4Var.Z != 3) {
                        if (qj4Var.k) {
                            long j = qj4Var.b0;
                            int i4 = qj4Var.K;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((iv3) ik4Var.f).a((hk4) ik4Var.g);
                        ((iv3) ik4Var.f).c((hk4) ik4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) ik4Var.d).size()) {
                            qj4 qj4Var2 = i > 0 ? (qj4) ((ArrayList) ik4Var.d).get(i - 1) : null;
                            qj4 qj4Var3 = (qj4) ((ArrayList) ik4Var.d).get(i);
                            if (qj4Var == null || qj4Var3 == qj4Var || (qj4Var3.q0 == qj4Var.q0 && fx3.b() >= 3000000)) {
                                if (i > 0 && !z2) {
                                    if (ik4Var.b && qj4Var2 != null && qj4Var2.j && qj4Var2.X0 >= 1048576 && qj4Var3.X0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && qj4Var3.X0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (qj4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) ik4Var.e).add(qj4Var3);
                                    } else if (qj4Var3.T && !qj4Var3.a0) {
                                        qj4Var3.j();
                                    }
                                    i5 = qj4Var3.X0;
                                }
                            } else if (qj4Var3.T && !qj4Var3.a0) {
                                qj4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) ik4Var.e).size(); i2++) {
                            ((qj4) ((ArrayList) ik4Var.e).get(i2)).p();
                        }
                        ik4Var.c = false;
                        break;
                    }
                }
                qj4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) ik4Var.d).size()) {
                }
                while (i2 < ((ArrayList) ik4Var.e).size()) {
                }
                ik4Var.c = false;
                break;
        }
    }
}
