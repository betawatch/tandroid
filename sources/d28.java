// default package

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d28 extends ye8 {
    public final /* synthetic */ z28 a;

    public d28(z28 z28Var) {
        this.a = z28Var;
    }

    @Override // ye8, ef8
    public final void A(int i) {
        z28 z28Var = this.a;
        byte b = z28Var.T0;
        z0a z0aVar = b == 1 ? z28Var.k1 : b == 4 ? (z0a) z28Var.l1.get(i) : b == 2 ? z28Var.m1 : b == 3 ? z28Var.n1 : (z0a) z28Var.j1.get(i);
        x28 x28Var = (x28) z28Var.o1.remove(z0aVar);
        if (x28Var == null) {
            return;
        }
        String f1 = z28.f1(z0aVar);
        byte b2 = z28Var.T0;
        String str = null;
        if (b2 == 1) {
            z28Var.k1 = null;
            str = b00.i("selfie", f1);
        } else if (b2 == 4) {
            str = b00.i("translation", f1);
        } else if (b2 == 2) {
            z28Var.m1 = null;
            str = b00.i("front", f1);
        } else if (b2 == 3) {
            z28Var.n1 = null;
            str = b00.i("reverse", f1);
        } else if (b2 == 0) {
            str = b00.i("files", f1);
        }
        if (str != null) {
            HashMap hashMap = z28Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = z28Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        z28Var.V1(z28Var.T0);
        z28Var.j0.removeView(x28Var);
    }

    @Override // ye8, ef8
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        z28 z28Var = this.a;
        if (i >= z28Var.j0.getChildCount()) {
            return null;
        }
        x28 x28Var = (x28) z28Var.j0.getChildAt(i);
        int[] iArr = new int[2];
        x28Var.c.getLocationInWindow(iArr);
        ff8 ff8Var = new ff8();
        ff8Var.b = iArr[0];
        ff8Var.c = iArr[1];
        ff8Var.d = z28Var.j0;
        ImageReceiver imageReceiver = x28Var.c.getImageReceiver();
        ff8Var.a = imageReceiver;
        ff8Var.e = imageReceiver.p();
        return ff8Var;
    }

    @Override // ye8, ef8
    public final String c0() {
        return this.a.T0 == 1 ? sc6.a0("PassportDeleteSelfieAlert", null, 2131747300, new Object[0]) : sc6.a0("PassportDeleteScanAlert", null, 2131747302, new Object[0]);
    }
}
