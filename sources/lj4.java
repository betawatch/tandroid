// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj4 b;

    public /* synthetic */ lj4(mj4 mj4Var, byte b) {
        this.a = b;
        this.b = mj4Var;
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
        ui4 ui4Var;
        int i;
        int i2;
        byte b = this.a;
        mj4 mj4Var = this.b;
        switch (b) {
            case 0:
                mj4Var.b(false);
                break;
            default:
                boolean z = mj4Var.b;
                int i3 = mj4Var.a;
                int f = (z ? ep7.s1(i3).q4.p3 : ep7.s1(i3).q4.q3).f();
                ((ArrayList) mj4Var.e).clear();
                if (mj4Var.b && !((ArrayList) mj4Var.d).isEmpty()) {
                    ui4Var = (ui4) ((ArrayList) mj4Var.d).get(0);
                    if (ui4Var.j && ui4Var.W0 >= 1048576 && !ui4Var.a && ui4Var.Y != 3) {
                        if (ui4Var.k) {
                            long j = ui4Var.a0;
                            int i4 = ui4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((iu3) mj4Var.f).a((lj4) mj4Var.g);
                        ((iu3) mj4Var.f).c((lj4) mj4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) mj4Var.d).size()) {
                            ui4 ui4Var2 = i > 0 ? (ui4) ((ArrayList) mj4Var.d).get(i - 1) : null;
                            ui4 ui4Var3 = (ui4) ((ArrayList) mj4Var.d).get(i);
                            if (ui4Var == null || ui4Var3 == ui4Var || (ui4Var3.p0 == ui4Var.p0 && fw3.d())) {
                                if (i > 0 && !z2) {
                                    if (mj4Var.b && ui4Var2 != null && ui4Var2.j && ui4Var2.W0 >= 1048576 && ui4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && ui4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (ui4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) mj4Var.e).add(ui4Var3);
                                    } else if (ui4Var3.S && !ui4Var3.Z) {
                                        ui4Var3.j();
                                    }
                                    i5 = ui4Var3.W0;
                                }
                            } else if (ui4Var3.S && !ui4Var3.Z) {
                                ui4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) mj4Var.e).size(); i2++) {
                            ((ui4) ((ArrayList) mj4Var.e).get(i2)).p();
                        }
                        mj4Var.c = false;
                        break;
                    }
                }
                ui4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) mj4Var.d).size()) {
                }
                while (i2 < ((ArrayList) mj4Var.e).size()) {
                }
                mj4Var.c = false;
                break;
        }
    }
}
