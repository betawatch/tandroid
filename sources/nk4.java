// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class nk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok4 b;

    public /* synthetic */ nk4(ok4 ok4Var, byte b) {
        this.a = b;
        this.b = ok4Var;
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
        wj4 wj4Var;
        int i;
        int i2;
        byte b = this.a;
        ok4 ok4Var = this.b;
        switch (b) {
            case 0:
                ok4Var.b(false);
                break;
            default:
                boolean z = ok4Var.b;
                int i3 = ok4Var.a;
                int f = (z ? cq7.w1(i3).r4.u3 : cq7.w1(i3).r4.v3).f();
                ((ArrayList) ok4Var.e).clear();
                if (ok4Var.b && !((ArrayList) ok4Var.d).isEmpty()) {
                    wj4Var = (wj4) ((ArrayList) ok4Var.d).get(0);
                    if (wj4Var.j && wj4Var.X0 >= 1048576 && !wj4Var.a && wj4Var.Z != 3) {
                        if (wj4Var.k) {
                            long j = wj4Var.b0;
                            int i4 = wj4Var.K;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((nv3) ok4Var.f).a((nk4) ok4Var.g);
                        ((nv3) ok4Var.f).c((nk4) ok4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) ok4Var.d).size()) {
                            wj4 wj4Var2 = i > 0 ? (wj4) ((ArrayList) ok4Var.d).get(i - 1) : null;
                            wj4 wj4Var3 = (wj4) ((ArrayList) ok4Var.d).get(i);
                            if (wj4Var == null || wj4Var3 == wj4Var || (wj4Var3.q0 == wj4Var.q0 && kx3.d())) {
                                if (i > 0 && !z2) {
                                    if (ok4Var.b && wj4Var2 != null && wj4Var2.j && wj4Var2.X0 >= 1048576 && wj4Var3.X0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && wj4Var3.X0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (wj4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) ok4Var.e).add(wj4Var3);
                                    } else if (wj4Var3.T && !wj4Var3.a0) {
                                        wj4Var3.j();
                                    }
                                    i5 = wj4Var3.X0;
                                }
                            } else if (wj4Var3.T && !wj4Var3.a0) {
                                wj4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) ok4Var.e).size(); i2++) {
                            ((wj4) ((ArrayList) ok4Var.e).get(i2)).p();
                        }
                        ok4Var.c = false;
                        break;
                    }
                }
                wj4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) ok4Var.d).size()) {
                }
                while (i2 < ((ArrayList) ok4Var.e).size()) {
                }
                ok4Var.c = false;
                break;
        }
    }
}
