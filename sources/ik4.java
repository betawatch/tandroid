// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ik4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk4 b;

    public /* synthetic */ ik4(jk4 jk4Var, byte b) {
        this.a = b;
        this.b = jk4Var;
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
        rj4 rj4Var;
        int i;
        int i2;
        byte b = this.a;
        jk4 jk4Var = this.b;
        switch (b) {
            case 0:
                jk4Var.b(false);
                break;
            default:
                boolean z = jk4Var.b;
                int i3 = jk4Var.a;
                int f = (z ? kq7.w1(i3).r4.w3 : kq7.w1(i3).r4.x3).f();
                ((ArrayList) jk4Var.e).clear();
                if (jk4Var.b && !((ArrayList) jk4Var.d).isEmpty()) {
                    rj4Var = (rj4) ((ArrayList) jk4Var.d).get(0);
                    if (rj4Var.j && rj4Var.X0 >= 1048576 && !rj4Var.a && rj4Var.Z != 3) {
                        if (rj4Var.k) {
                            long j = rj4Var.b0;
                            int i4 = rj4Var.K;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((jv3) jk4Var.f).a((ik4) jk4Var.g);
                        ((jv3) jk4Var.f).c((ik4) jk4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) jk4Var.d).size()) {
                            rj4 rj4Var2 = i > 0 ? (rj4) ((ArrayList) jk4Var.d).get(i - 1) : null;
                            rj4 rj4Var3 = (rj4) ((ArrayList) jk4Var.d).get(i);
                            if (rj4Var == null || rj4Var3 == rj4Var || (rj4Var3.q0 == rj4Var.q0 && gx3.b() >= 3000000)) {
                                if (i > 0 && !z2) {
                                    if (jk4Var.b && rj4Var2 != null && rj4Var2.j && rj4Var2.X0 >= 1048576 && rj4Var3.X0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && rj4Var3.X0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (rj4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) jk4Var.e).add(rj4Var3);
                                    } else if (rj4Var3.T && !rj4Var3.a0) {
                                        rj4Var3.j();
                                    }
                                    i5 = rj4Var3.X0;
                                }
                            } else if (rj4Var3.T && !rj4Var3.a0) {
                                rj4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) jk4Var.e).size(); i2++) {
                            ((rj4) ((ArrayList) jk4Var.e).get(i2)).p();
                        }
                        jk4Var.c = false;
                        break;
                    }
                }
                rj4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) jk4Var.d).size()) {
                }
                while (i2 < ((ArrayList) jk4Var.e).size()) {
                }
                jk4Var.c = false;
                break;
        }
    }
}
