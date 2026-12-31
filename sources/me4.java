// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class me4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne4 b;

    public /* synthetic */ me4(ne4 ne4Var, byte b) {
        this.a = b;
        this.b = ne4Var;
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
        wd4 wd4Var;
        int i;
        int i2;
        byte b = this.a;
        ne4 ne4Var = this.b;
        switch (b) {
            case 0:
                ne4Var.b(false);
                break;
            default:
                boolean z = ne4Var.b;
                int i3 = ne4Var.a;
                int f = (z ? gg7.w1(i3).r4.x3 : gg7.w1(i3).r4.y3).f();
                ((ArrayList) ne4Var.e).clear();
                if (ne4Var.b && !((ArrayList) ne4Var.d).isEmpty()) {
                    wd4Var = (wd4) ((ArrayList) ne4Var.d).get(0);
                    if (wd4Var.j && wd4Var.T0 >= 1048576 && !wd4Var.a && wd4Var.X != 3) {
                        if (wd4Var.k) {
                            long j = wd4Var.Z;
                            int i4 = wd4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((tq3) ne4Var.f).a((me4) ne4Var.g);
                        ((tq3) ne4Var.f).c((me4) ne4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) ne4Var.d).size()) {
                            wd4 wd4Var2 = i > 0 ? (wd4) ((ArrayList) ne4Var.d).get(i - 1) : null;
                            wd4 wd4Var3 = (wd4) ((ArrayList) ne4Var.d).get(i);
                            if (wd4Var == null || wd4Var3 == wd4Var || (wd4Var3.o0 == wd4Var.o0 && ps3.b() >= 3000000)) {
                                if (i > 0 && !z2) {
                                    if (ne4Var.b && wd4Var2 != null && wd4Var2.j && wd4Var2.T0 >= 1048576 && wd4Var3.T0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && wd4Var3.T0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (wd4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) ne4Var.e).add(wd4Var3);
                                    } else if (wd4Var3.R && !wd4Var3.Y) {
                                        wd4Var3.m();
                                    }
                                    i5 = wd4Var3.T0;
                                }
                            } else if (wd4Var3.R && !wd4Var3.Y) {
                                wd4Var3.m();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) ne4Var.e).size(); i2++) {
                            ((wd4) ((ArrayList) ne4Var.e).get(i2)).r();
                        }
                        ne4Var.c = false;
                        break;
                    }
                }
                wd4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) ne4Var.d).size()) {
                }
                while (i2 < ((ArrayList) ne4Var.e).size()) {
                }
                ne4Var.c = false;
                break;
        }
    }
}
