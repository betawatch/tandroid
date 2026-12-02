// default package

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class e58 extends bi8 {
    public final /* synthetic */ b68 a;

    public e58(b68 b68Var) {
        this.a = b68Var;
    }

    @Override // bi8, hi8
    public final void A(int i) {
        b68 b68Var = this.a;
        byte b = b68Var.T0;
        z3a z3aVar = b == 1 ? b68Var.k1 : b == 4 ? (z3a) b68Var.l1.get(i) : b == 2 ? b68Var.m1 : b == 3 ? b68Var.n1 : (z3a) b68Var.j1.get(i);
        z58 z58Var = (z58) b68Var.o1.remove(z3aVar);
        if (z58Var == null) {
            return;
        }
        String g1 = b68.g1(z3aVar);
        byte b2 = b68Var.T0;
        String str = null;
        if (b2 == 1) {
            b68Var.k1 = null;
            str = z00.i("selfie", g1);
        } else if (b2 == 4) {
            str = z00.i("translation", g1);
        } else if (b2 == 2) {
            b68Var.m1 = null;
            str = z00.i("front", g1);
        } else if (b2 == 3) {
            b68Var.n1 = null;
            str = z00.i("reverse", g1);
        } else if (b2 == 0) {
            str = z00.i("files", g1);
        }
        if (str != null) {
            HashMap hashMap = b68Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = b68Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        b68Var.W1(b68Var.T0);
        b68Var.j0.removeView(z58Var);
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        b68 b68Var = this.a;
        if (i >= b68Var.j0.getChildCount()) {
            return null;
        }
        z58 z58Var = (z58) b68Var.j0.getChildAt(i);
        int[] iArr = new int[2];
        z58Var.c.getLocationInWindow(iArr);
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = b68Var.j0;
        ImageReceiver imageReceiver = z58Var.c.getImageReceiver();
        ii8Var.a = imageReceiver;
        ii8Var.e = imageReceiver.p();
        return ii8Var;
    }

    @Override // bi8, hi8
    public final String c0() {
        return this.a.T0 == 1 ? pf6.a0("PassportDeleteSelfieAlert", null, 2131747295, new Object[0]) : pf6.a0("PassportDeleteScanAlert", null, 2131747297, new Object[0]);
    }
}
