// default package

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ma8 extends kn8 {
    public final /* synthetic */ jb8 a;

    public ma8(jb8 jb8Var) {
        this.a = jb8Var;
    }

    @Override // kn8, qn8
    public final void A(int i) {
        jb8 jb8Var = this.a;
        byte b = jb8Var.T0;
        i9a i9aVar = b == 1 ? jb8Var.k1 : b == 4 ? (i9a) jb8Var.l1.get(i) : b == 2 ? jb8Var.m1 : b == 3 ? jb8Var.n1 : (i9a) jb8Var.j1.get(i);
        hb8 hb8Var = (hb8) jb8Var.o1.remove(i9aVar);
        if (hb8Var == null) {
            return;
        }
        String h1 = jb8.h1(i9aVar);
        byte b2 = jb8Var.T0;
        String str = null;
        if (b2 == 1) {
            jb8Var.k1 = null;
            str = o40.j("selfie", h1);
        } else if (b2 == 4) {
            str = o40.j("translation", h1);
        } else if (b2 == 2) {
            jb8Var.m1 = null;
            str = o40.j("front", h1);
        } else if (b2 == 3) {
            jb8Var.n1 = null;
            str = o40.j("reverse", h1);
        } else if (b2 == 0) {
            str = o40.j("files", h1);
        }
        if (str != null) {
            HashMap hashMap = jb8Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = jb8Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        jb8Var.X1(jb8Var.T0);
        jb8Var.j0.removeView(hb8Var);
    }

    @Override // kn8, qn8
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        jb8 jb8Var = this.a;
        if (i >= jb8Var.j0.getChildCount()) {
            return null;
        }
        hb8 hb8Var = (hb8) jb8Var.j0.getChildAt(i);
        int[] iArr = new int[2];
        hb8Var.c.getLocationInWindow(iArr);
        rn8 rn8Var = new rn8();
        rn8Var.b = iArr[0];
        rn8Var.c = iArr[1];
        rn8Var.d = jb8Var.j0;
        ImageReceiver imageReceiver = hb8Var.c.getImageReceiver();
        rn8Var.a = imageReceiver;
        rn8Var.e = imageReceiver.o();
        return rn8Var;
    }

    @Override // kn8, qn8
    public final String c0() {
        return this.a.T0 == 1 ? wi6.a0("PassportDeleteSelfieAlert", null, 2131747174, new Object[0]) : wi6.a0("PassportDeleteScanAlert", null, 2131747176, new Object[0]);
    }
}
