// default package

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o38 extends kf8 {
    public final /* synthetic */ i48 a;

    public o38(i48 i48Var) {
        this.a = i48Var;
    }

    @Override // kf8, qf8
    public final void A(int i) {
        i48 i48Var = this.a;
        byte b = i48Var.W0;
        cy9 cy9Var = b == 1 ? i48Var.n1 : b == 4 ? (cy9) i48Var.o1.get(i) : b == 2 ? i48Var.p1 : b == 3 ? i48Var.q1 : (cy9) i48Var.m1.get(i);
        g48 g48Var = (g48) i48Var.r1.remove(cy9Var);
        if (g48Var == null) {
            return;
        }
        String o1 = i48.o1(cy9Var);
        byte b2 = i48Var.W0;
        String str = null;
        if (b2 == 1) {
            i48Var.n1 = null;
            str = b50.i("selfie", o1);
        } else if (b2 == 4) {
            str = b50.i("translation", o1);
        } else if (b2 == 2) {
            i48Var.p1 = null;
            str = b50.i("front", o1);
        } else if (b2 == 3) {
            i48Var.q1 = null;
            str = b50.i("reverse", o1);
        } else if (b2 == 0) {
            str = b50.i("files", o1);
        }
        if (str != null) {
            HashMap hashMap = i48Var.B1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = i48Var.C1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        i48Var.e2(i48Var.W0);
        i48Var.m0.removeView(g48Var);
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        i48 i48Var = this.a;
        if (i >= i48Var.m0.getChildCount()) {
            return null;
        }
        g48 g48Var = (g48) i48Var.m0.getChildAt(i);
        int[] iArr = new int[2];
        g48Var.c.getLocationInWindow(iArr);
        rf8 rf8Var = new rf8();
        rf8Var.b = iArr[0];
        rf8Var.c = iArr[1];
        rf8Var.d = i48Var.m0;
        ImageReceiver imageReceiver = g48Var.c.getImageReceiver();
        rf8Var.a = imageReceiver;
        rf8Var.e = imageReceiver.o();
        return rf8Var;
    }

    @Override // kf8, qf8
    public final String c0() {
        return this.a.W0 == 1 ? md6.a0("PassportDeleteSelfieAlert", null, 2131747113, new Object[0]) : md6.a0("PassportDeleteScanAlert", null, 2131747115, new Object[0]);
    }
}
