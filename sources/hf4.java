// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class hf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ if4 b;

    public /* synthetic */ hf4(if4 if4Var, byte b) {
        this.a = b;
        this.b = if4Var;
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
        qe4 qe4Var;
        int i;
        int i2;
        byte b = this.a;
        if4 if4Var = this.b;
        switch (b) {
            case 0:
                if4Var.b(false);
                break;
            default:
                boolean z = if4Var.b;
                int i3 = if4Var.a;
                int f = (z ? li7.s1(i3).n4.p3 : li7.s1(i3).n4.q3).f();
                ((ArrayList) if4Var.e).clear();
                if (if4Var.b && !((ArrayList) if4Var.d).isEmpty()) {
                    qe4Var = (qe4) ((ArrayList) if4Var.d).get(0);
                    if (qe4Var.j && qe4Var.W0 >= 1048576 && !qe4Var.a && qe4Var.Y != 3) {
                        if (qe4Var.k) {
                            long j = qe4Var.a0;
                            int i4 = qe4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((cr3) if4Var.f).a((hf4) if4Var.g);
                        ((cr3) if4Var.f).c((hf4) if4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) if4Var.d).size()) {
                            qe4 qe4Var2 = i > 0 ? (qe4) ((ArrayList) if4Var.d).get(i - 1) : null;
                            qe4 qe4Var3 = (qe4) ((ArrayList) if4Var.d).get(i);
                            if (qe4Var == null || qe4Var3 == qe4Var || (qe4Var3.p0 == qe4Var.p0 && ys3.d())) {
                                if (i > 0 && !z2) {
                                    if (if4Var.b && qe4Var2 != null && qe4Var2.j && qe4Var2.W0 >= 1048576 && qe4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && qe4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (qe4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) if4Var.e).add(qe4Var3);
                                    } else if (qe4Var3.S && !qe4Var3.Z) {
                                        qe4Var3.j();
                                    }
                                    i5 = qe4Var3.W0;
                                }
                            } else if (qe4Var3.S && !qe4Var3.Z) {
                                qe4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) if4Var.e).size(); i2++) {
                            ((qe4) ((ArrayList) if4Var.e).get(i2)).p();
                        }
                        if4Var.c = false;
                        break;
                    }
                }
                qe4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) if4Var.d).size()) {
                }
                while (i2 < ((ArrayList) if4Var.e).size()) {
                }
                if4Var.c = false;
                break;
        }
    }
}
