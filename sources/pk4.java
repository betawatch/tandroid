// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class pk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk4 b;

    public /* synthetic */ pk4(qk4 qk4Var, byte b) {
        this.a = b;
        this.b = qk4Var;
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
        yj4 yj4Var;
        int i;
        int i2;
        byte b = this.a;
        qk4 qk4Var = this.b;
        switch (b) {
            case 0:
                qk4Var.b(false);
                break;
            default:
                boolean z = qk4Var.b;
                int i3 = qk4Var.a;
                int f = (z ? pq7.v1(i3).r4.u3 : pq7.v1(i3).r4.v3).f();
                ((ArrayList) qk4Var.e).clear();
                if (qk4Var.b && !((ArrayList) qk4Var.d).isEmpty()) {
                    yj4Var = (yj4) ((ArrayList) qk4Var.d).get(0);
                    if (yj4Var.j && yj4Var.X0 >= 1048576 && !yj4Var.a && yj4Var.Z != 3) {
                        if (yj4Var.k) {
                            long j = yj4Var.b0;
                            int i4 = yj4Var.K;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((pv3) qk4Var.f).a((pk4) qk4Var.g);
                        ((pv3) qk4Var.f).c((pk4) qk4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) qk4Var.d).size()) {
                            yj4 yj4Var2 = i > 0 ? (yj4) ((ArrayList) qk4Var.d).get(i - 1) : null;
                            yj4 yj4Var3 = (yj4) ((ArrayList) qk4Var.d).get(i);
                            if (yj4Var == null || yj4Var3 == yj4Var || (yj4Var3.q0 == yj4Var.q0 && mx3.d())) {
                                if (i > 0 && !z2) {
                                    if (qk4Var.b && yj4Var2 != null && yj4Var2.j && yj4Var2.X0 >= 1048576 && yj4Var3.X0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && yj4Var3.X0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (yj4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) qk4Var.e).add(yj4Var3);
                                    } else if (yj4Var3.T && !yj4Var3.a0) {
                                        yj4Var3.j();
                                    }
                                    i5 = yj4Var3.X0;
                                }
                            } else if (yj4Var3.T && !yj4Var3.a0) {
                                yj4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) qk4Var.e).size(); i2++) {
                            ((yj4) ((ArrayList) qk4Var.e).get(i2)).p();
                        }
                        qk4Var.c = false;
                        break;
                    }
                }
                yj4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) qk4Var.d).size()) {
                }
                while (i2 < ((ArrayList) qk4Var.e).size()) {
                }
                qk4Var.c = false;
                break;
        }
    }
}
