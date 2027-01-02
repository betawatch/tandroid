// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class tc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc4 b;

    public /* synthetic */ tc4(uc4 uc4Var, byte b) {
        this.a = b;
        this.b = uc4Var;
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
        dc4 dc4Var;
        int i;
        int i2;
        byte b = this.a;
        uc4 uc4Var = this.b;
        switch (b) {
            case 0:
                uc4Var.b(false);
                break;
            default:
                boolean z = uc4Var.b;
                int i3 = uc4Var.a;
                int f = (z ? rd7.w1(i3).r4.x3 : rd7.w1(i3).r4.y3).f();
                ((ArrayList) uc4Var.e).clear();
                if (uc4Var.b && !((ArrayList) uc4Var.d).isEmpty()) {
                    dc4Var = (dc4) ((ArrayList) uc4Var.d).get(0);
                    if (dc4Var.j && dc4Var.T0 >= 1048576 && !dc4Var.a && dc4Var.X != 3) {
                        if (dc4Var.k) {
                            long j = dc4Var.Z;
                            int i4 = dc4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((kp3) uc4Var.f).a((tc4) uc4Var.g);
                        ((kp3) uc4Var.f).c((tc4) uc4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) uc4Var.d).size()) {
                            dc4 dc4Var2 = i > 0 ? (dc4) ((ArrayList) uc4Var.d).get(i - 1) : null;
                            dc4 dc4Var3 = (dc4) ((ArrayList) uc4Var.d).get(i);
                            if (dc4Var == null || dc4Var3 == dc4Var || (dc4Var3.o0 == dc4Var.o0 && gr3.c() >= 3000000)) {
                                if (i > 0 && !z2) {
                                    if (uc4Var.b && dc4Var2 != null && dc4Var2.j && dc4Var2.T0 >= 1048576 && dc4Var3.T0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && dc4Var3.T0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (dc4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) uc4Var.e).add(dc4Var3);
                                    } else if (dc4Var3.R && !dc4Var3.Y) {
                                        dc4Var3.m();
                                    }
                                    i5 = dc4Var3.T0;
                                }
                            } else if (dc4Var3.R && !dc4Var3.Y) {
                                dc4Var3.m();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) uc4Var.e).size(); i2++) {
                            ((dc4) ((ArrayList) uc4Var.e).get(i2)).r();
                        }
                        uc4Var.c = false;
                        break;
                    }
                }
                dc4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) uc4Var.d).size()) {
                }
                while (i2 < ((ArrayList) uc4Var.e).size()) {
                }
                uc4Var.c = false;
                break;
        }
    }
}
