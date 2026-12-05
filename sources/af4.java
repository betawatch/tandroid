// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class af4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf4 b;

    public /* synthetic */ af4(bf4 bf4Var, byte b) {
        this.a = b;
        this.b = bf4Var;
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
        je4 je4Var;
        int i;
        int i2;
        byte b = this.a;
        bf4 bf4Var = this.b;
        switch (b) {
            case 0:
                bf4Var.b(false);
                break;
            default:
                boolean z = bf4Var.b;
                int i3 = bf4Var.a;
                int f = (z ? kh7.s1(i3).n4.q3 : kh7.s1(i3).n4.r3).f();
                ((ArrayList) bf4Var.e).clear();
                if (bf4Var.b && !((ArrayList) bf4Var.d).isEmpty()) {
                    je4Var = (je4) ((ArrayList) bf4Var.d).get(0);
                    if (je4Var.j && je4Var.W0 >= 1048576 && !je4Var.a && je4Var.Y != 3) {
                        if (je4Var.k) {
                            long j = je4Var.a0;
                            int i4 = je4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((vq3) bf4Var.f).a((af4) bf4Var.g);
                        ((vq3) bf4Var.f).c((af4) bf4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) bf4Var.d).size()) {
                            je4 je4Var2 = i > 0 ? (je4) ((ArrayList) bf4Var.d).get(i - 1) : null;
                            je4 je4Var3 = (je4) ((ArrayList) bf4Var.d).get(i);
                            if (je4Var == null || je4Var3 == je4Var || (je4Var3.p0 == je4Var.p0 && ss3.d())) {
                                if (i > 0 && !z2) {
                                    if (bf4Var.b && je4Var2 != null && je4Var2.j && je4Var2.W0 >= 1048576 && je4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && je4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (je4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) bf4Var.e).add(je4Var3);
                                    } else if (je4Var3.S && !je4Var3.Z) {
                                        je4Var3.j();
                                    }
                                    i5 = je4Var3.W0;
                                }
                            } else if (je4Var3.S && !je4Var3.Z) {
                                je4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) bf4Var.e).size(); i2++) {
                            ((je4) ((ArrayList) bf4Var.e).get(i2)).p();
                        }
                        bf4Var.c = false;
                        break;
                    }
                }
                je4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) bf4Var.d).size()) {
                }
                while (i2 < ((ArrayList) bf4Var.e).size()) {
                }
                bf4Var.c = false;
                break;
        }
    }
}
