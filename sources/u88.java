// default package

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u88 extends sl8 {
    public final /* synthetic */ s98 a;

    public u88(s98 s98Var) {
        this.a = s98Var;
    }

    @Override // sl8, yl8
    public final void A(int i) {
        s98 s98Var = this.a;
        byte b = s98Var.T0;
        l7a l7aVar = b == 1 ? s98Var.k1 : b == 4 ? (l7a) s98Var.l1.get(i) : b == 2 ? s98Var.m1 : b == 3 ? s98Var.n1 : (l7a) s98Var.j1.get(i);
        q98 q98Var = (q98) s98Var.o1.remove(l7aVar);
        if (q98Var == null) {
            return;
        }
        String h1 = s98.h1(l7aVar);
        byte b2 = s98Var.T0;
        String str = null;
        if (b2 == 1) {
            s98Var.k1 = null;
            str = o40.j("selfie", h1);
        } else if (b2 == 4) {
            str = o40.j("translation", h1);
        } else if (b2 == 2) {
            s98Var.m1 = null;
            str = o40.j("front", h1);
        } else if (b2 == 3) {
            s98Var.n1 = null;
            str = o40.j("reverse", h1);
        } else if (b2 == 0) {
            str = o40.j("files", h1);
        }
        if (str != null) {
            HashMap hashMap = s98Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = s98Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        s98Var.X1(s98Var.T0);
        s98Var.j0.removeView(q98Var);
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        s98 s98Var = this.a;
        if (i >= s98Var.j0.getChildCount()) {
            return null;
        }
        q98 q98Var = (q98) s98Var.j0.getChildAt(i);
        int[] iArr = new int[2];
        q98Var.c.getLocationInWindow(iArr);
        zl8 zl8Var = new zl8();
        zl8Var.b = iArr[0];
        zl8Var.c = iArr[1];
        zl8Var.d = s98Var.j0;
        ImageReceiver imageReceiver = q98Var.c.getImageReceiver();
        zl8Var.a = imageReceiver;
        zl8Var.e = imageReceiver.p();
        return zl8Var;
    }

    @Override // sl8, yl8
    public final String c0() {
        return this.a.T0 == 1 ? ii6.a0("PassportDeleteSelfieAlert", null, 2131747223, new Object[0]) : ii6.a0("PassportDeleteScanAlert", null, 2131747225, new Object[0]);
    }
}
