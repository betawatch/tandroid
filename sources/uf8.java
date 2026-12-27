// default package

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uf8 extends ss8 {
    public final /* synthetic */ rg8 a;

    public uf8(rg8 rg8Var) {
        this.a = rg8Var;
    }

    @Override // ss8, ys8
    public final void A(int i) {
        rg8 rg8Var = this.a;
        byte b = rg8Var.W0;
        nfa nfaVar = b == 1 ? rg8Var.n1 : b == 4 ? (nfa) rg8Var.o1.get(i) : b == 2 ? rg8Var.p1 : b == 3 ? rg8Var.q1 : (nfa) rg8Var.m1.get(i);
        pg8 pg8Var = (pg8) rg8Var.r1.remove(nfaVar);
        if (pg8Var == null) {
            return;
        }
        String o1 = rg8.o1(nfaVar);
        byte b2 = rg8Var.W0;
        String str = null;
        if (b2 == 1) {
            rg8Var.n1 = null;
            str = w50.i("selfie", o1);
        } else if (b2 == 4) {
            str = w50.i("translation", o1);
        } else if (b2 == 2) {
            rg8Var.p1 = null;
            str = w50.i("front", o1);
        } else if (b2 == 3) {
            rg8Var.q1 = null;
            str = w50.i("reverse", o1);
        } else if (b2 == 0) {
            str = w50.i("files", o1);
        }
        if (str != null) {
            HashMap hashMap = rg8Var.B1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = rg8Var.C1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        rg8Var.e2(rg8Var.W0);
        rg8Var.m0.removeView(pg8Var);
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        rg8 rg8Var = this.a;
        if (i >= rg8Var.m0.getChildCount()) {
            return null;
        }
        pg8 pg8Var = (pg8) rg8Var.m0.getChildAt(i);
        int[] iArr = new int[2];
        pg8Var.c.getLocationInWindow(iArr);
        zs8 zs8Var = new zs8();
        zs8Var.b = iArr[0];
        zs8Var.c = iArr[1];
        zs8Var.d = rg8Var.m0;
        ImageReceiver imageReceiver = pg8Var.c.getImageReceiver();
        zs8Var.a = imageReceiver;
        zs8Var.e = imageReceiver.o();
        return zs8Var;
    }

    @Override // ss8, ys8
    public final String c0() {
        return this.a.W0 == 1 ? oo6.a0("PassportDeleteSelfieAlert", null, 2131747146, new Object[0]) : oo6.a0("PassportDeleteScanAlert", null, 2131747148, new Object[0]);
    }
}
