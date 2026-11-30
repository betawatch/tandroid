// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ad4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd4 b;

    public /* synthetic */ ad4(bd4 bd4Var, byte b) {
        this.a = b;
        this.b = bd4Var;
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
        jc4 jc4Var;
        int i;
        int i2;
        byte b = this.a;
        bd4 bd4Var = this.b;
        switch (b) {
            case 0:
                bd4Var.b(false);
                break;
            default:
                boolean z = bd4Var.b;
                int i3 = bd4Var.a;
                int f = (z ? ef7.s1(i3).l4.o3 : ef7.s1(i3).l4.p3).f();
                ((ArrayList) bd4Var.e).clear();
                if (bd4Var.b && !((ArrayList) bd4Var.d).isEmpty()) {
                    jc4Var = (jc4) ((ArrayList) bd4Var.d).get(0);
                    if (jc4Var.j && jc4Var.W0 >= 1048576 && !jc4Var.a && jc4Var.Y != 3) {
                        if (jc4Var.k) {
                            long j = jc4Var.a0;
                            int i4 = jc4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((gp3) bd4Var.f).a((ad4) bd4Var.g);
                        ((gp3) bd4Var.f).d((ad4) bd4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) bd4Var.d).size()) {
                            jc4 jc4Var2 = i > 0 ? (jc4) ((ArrayList) bd4Var.d).get(i - 1) : null;
                            jc4 jc4Var3 = (jc4) ((ArrayList) bd4Var.d).get(i);
                            if (jc4Var == null || jc4Var3 == jc4Var || (jc4Var3.p0 == jc4Var.p0 && cr3.d())) {
                                if (i > 0 && !z2) {
                                    if (bd4Var.b && jc4Var2 != null && jc4Var2.j && jc4Var2.W0 >= 1048576 && jc4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && jc4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (jc4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) bd4Var.e).add(jc4Var3);
                                    } else if (jc4Var3.S && !jc4Var3.Z) {
                                        jc4Var3.j();
                                    }
                                    i5 = jc4Var3.W0;
                                }
                            } else if (jc4Var3.S && !jc4Var3.Z) {
                                jc4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) bd4Var.e).size(); i2++) {
                            ((jc4) ((ArrayList) bd4Var.e).get(i2)).p();
                        }
                        bd4Var.c = false;
                        break;
                    }
                }
                jc4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) bd4Var.d).size()) {
                }
                while (i2 < ((ArrayList) bd4Var.e).size()) {
                }
                bd4Var.c = false;
                break;
        }
    }
}
