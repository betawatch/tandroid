// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg4 b;

    public /* synthetic */ qg4(rg4 rg4Var, byte b) {
        this.a = b;
        this.b = rg4Var;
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
        ag4 ag4Var;
        int i;
        int i2;
        byte b = this.a;
        rg4 rg4Var = this.b;
        switch (b) {
            case 0:
                rg4Var.b(false);
                break;
            default:
                boolean z = rg4Var.b;
                int i3 = rg4Var.a;
                int f = (z ? mk7.w1(i3).r4.x3 : mk7.w1(i3).r4.y3).f();
                ((ArrayList) rg4Var.e).clear();
                if (rg4Var.b && !((ArrayList) rg4Var.d).isEmpty()) {
                    ag4Var = (ag4) ((ArrayList) rg4Var.d).get(0);
                    if (ag4Var.j && ag4Var.T0 >= 1048576 && !ag4Var.a && ag4Var.X != 3) {
                        if (ag4Var.k) {
                            long j = ag4Var.Z;
                            int i4 = ag4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((js3) rg4Var.f).a((qg4) rg4Var.g);
                        ((js3) rg4Var.f).c((qg4) rg4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) rg4Var.d).size()) {
                            ag4 ag4Var2 = i > 0 ? (ag4) ((ArrayList) rg4Var.d).get(i - 1) : null;
                            ag4 ag4Var3 = (ag4) ((ArrayList) rg4Var.d).get(i);
                            if (ag4Var == null || ag4Var3 == ag4Var || (ag4Var3.o0 == ag4Var.o0 && fu3.b() >= 3000000)) {
                                if (i > 0 && !z2) {
                                    if (rg4Var.b && ag4Var2 != null && ag4Var2.j && ag4Var2.T0 >= 1048576 && ag4Var3.T0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && ag4Var3.T0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (ag4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) rg4Var.e).add(ag4Var3);
                                    } else if (ag4Var3.R && !ag4Var3.Y) {
                                        ag4Var3.m();
                                    }
                                    i5 = ag4Var3.T0;
                                }
                            } else if (ag4Var3.R && !ag4Var3.Y) {
                                ag4Var3.m();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) rg4Var.e).size(); i2++) {
                            ((ag4) ((ArrayList) rg4Var.e).get(i2)).r();
                        }
                        rg4Var.c = false;
                        break;
                    }
                }
                ag4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) rg4Var.d).size()) {
                }
                while (i2 < ((ArrayList) rg4Var.e).size()) {
                }
                rg4Var.c = false;
                break;
        }
    }
}
