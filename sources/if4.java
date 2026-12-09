// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class if4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jf4 b;

    public /* synthetic */ if4(jf4 jf4Var, byte b) {
        this.a = b;
        this.b = jf4Var;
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
        re4 re4Var;
        int i;
        int i2;
        byte b = this.a;
        jf4 jf4Var = this.b;
        switch (b) {
            case 0:
                jf4Var.b(false);
                break;
            default:
                boolean z = jf4Var.b;
                int i3 = jf4Var.a;
                int f = (z ? xi7.s1(i3).n4.q3 : xi7.s1(i3).n4.r3).f();
                ((ArrayList) jf4Var.e).clear();
                if (jf4Var.b && !((ArrayList) jf4Var.d).isEmpty()) {
                    re4Var = (re4) ((ArrayList) jf4Var.d).get(0);
                    if (re4Var.j && re4Var.W0 >= 1048576 && !re4Var.a && re4Var.Y != 3) {
                        if (re4Var.k) {
                            long j = re4Var.a0;
                            int i4 = re4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((dr3) jf4Var.f).a((if4) jf4Var.g);
                        ((dr3) jf4Var.f).c((if4) jf4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) jf4Var.d).size()) {
                            re4 re4Var2 = i > 0 ? (re4) ((ArrayList) jf4Var.d).get(i - 1) : null;
                            re4 re4Var3 = (re4) ((ArrayList) jf4Var.d).get(i);
                            if (re4Var == null || re4Var3 == re4Var || (re4Var3.p0 == re4Var.p0 && at3.d())) {
                                if (i > 0 && !z2) {
                                    if (jf4Var.b && re4Var2 != null && re4Var2.j && re4Var2.W0 >= 1048576 && re4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && re4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (re4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) jf4Var.e).add(re4Var3);
                                    } else if (re4Var3.S && !re4Var3.Z) {
                                        re4Var3.j();
                                    }
                                    i5 = re4Var3.W0;
                                }
                            } else if (re4Var3.S && !re4Var3.Z) {
                                re4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) jf4Var.e).size(); i2++) {
                            ((re4) ((ArrayList) jf4Var.e).get(i2)).p();
                        }
                        jf4Var.c = false;
                        break;
                    }
                }
                re4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) jf4Var.d).size()) {
                }
                while (i2 < ((ArrayList) jf4Var.e).size()) {
                }
                jf4Var.c = false;
                break;
        }
    }
}
