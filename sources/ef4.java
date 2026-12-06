// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ef4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff4 b;

    public /* synthetic */ ef4(ff4 ff4Var, byte b) {
        this.a = b;
        this.b = ff4Var;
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
        ne4 ne4Var;
        int i;
        int i2;
        byte b = this.a;
        ff4 ff4Var = this.b;
        switch (b) {
            case 0:
                ff4Var.b(false);
                break;
            default:
                boolean z = ff4Var.b;
                int i3 = ff4Var.a;
                int f = (z ? qh7.s1(i3).n4.q3 : qh7.s1(i3).n4.r3).f();
                ((ArrayList) ff4Var.e).clear();
                if (ff4Var.b && !((ArrayList) ff4Var.d).isEmpty()) {
                    ne4Var = (ne4) ((ArrayList) ff4Var.d).get(0);
                    if (ne4Var.j && ne4Var.W0 >= 1048576 && !ne4Var.a && ne4Var.Y != 3) {
                        if (ne4Var.k) {
                            long j = ne4Var.a0;
                            int i4 = ne4Var.J;
                            if (i4 <= 0) {
                                i4 = 1048576;
                            }
                            break;
                        }
                        ((ar3) ff4Var.f).a((ef4) ff4Var.g);
                        ((ar3) ff4Var.f).c((ef4) ff4Var.g, 250L);
                        i = 0;
                        boolean z2 = false;
                        int i5 = 0;
                        while (i < ((ArrayList) ff4Var.d).size()) {
                            ne4 ne4Var2 = i > 0 ? (ne4) ((ArrayList) ff4Var.d).get(i - 1) : null;
                            ne4 ne4Var3 = (ne4) ((ArrayList) ff4Var.d).get(i);
                            if (ne4Var == null || ne4Var3 == ne4Var || (ne4Var3.p0 == ne4Var.p0 && ws3.d())) {
                                if (i > 0 && !z2) {
                                    if (ff4Var.b && ne4Var2 != null && ne4Var2.j && ne4Var2.W0 >= 1048576 && ne4Var3.W0 <= 0) {
                                        z2 = true;
                                    }
                                    if (i5 > 0 && ne4Var3.W0 == 0) {
                                        z2 = true;
                                    }
                                }
                                if (ne4Var3.a) {
                                    f++;
                                } else {
                                    if (!z2 && i < f) {
                                        ((ArrayList) ff4Var.e).add(ne4Var3);
                                    } else if (ne4Var3.S && !ne4Var3.Z) {
                                        ne4Var3.j();
                                    }
                                    i5 = ne4Var3.W0;
                                }
                            } else if (ne4Var3.S && !ne4Var3.Z) {
                                ne4Var3.j();
                            }
                            i++;
                        }
                        for (i2 = 0; i2 < ((ArrayList) ff4Var.e).size(); i2++) {
                            ((ne4) ((ArrayList) ff4Var.e).get(i2)).p();
                        }
                        ff4Var.c = false;
                        break;
                    }
                }
                ne4Var = null;
                i = 0;
                boolean z22 = false;
                int i52 = 0;
                while (i < ((ArrayList) ff4Var.d).size()) {
                }
                while (i2 < ((ArrayList) ff4Var.e).size()) {
                }
                ff4Var.c = false;
                break;
        }
    }
}
