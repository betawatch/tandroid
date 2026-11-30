// default package

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k38 extends gg8 {
    public final /* synthetic */ g48 a;

    public k38(g48 g48Var) {
        this.a = g48Var;
    }

    @Override // gg8, mg8
    public final void A(int i) {
        g48 g48Var = this.a;
        byte b = g48Var.T0;
        g2a g2aVar = b == 1 ? g48Var.k1 : b == 4 ? (g2a) g48Var.l1.get(i) : b == 2 ? g48Var.m1 : b == 3 ? g48Var.n1 : (g2a) g48Var.j1.get(i);
        e48 e48Var = (e48) g48Var.o1.remove(g2aVar);
        if (e48Var == null) {
            return;
        }
        String f1 = g48.f1(g2aVar);
        byte b2 = g48Var.T0;
        String str = null;
        if (b2 == 1) {
            g48Var.k1 = null;
            str = b00.i("selfie", f1);
        } else if (b2 == 4) {
            str = b00.i("translation", f1);
        } else if (b2 == 2) {
            g48Var.m1 = null;
            str = b00.i("front", f1);
        } else if (b2 == 3) {
            g48Var.n1 = null;
            str = b00.i("reverse", f1);
        } else if (b2 == 0) {
            str = b00.i("files", f1);
        }
        if (str != null) {
            HashMap hashMap = g48Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = g48Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        g48Var.V1(g48Var.T0);
        g48Var.j0.removeView(e48Var);
    }

    @Override // gg8, mg8
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        g48 g48Var = this.a;
        if (i >= g48Var.j0.getChildCount()) {
            return null;
        }
        e48 e48Var = (e48) g48Var.j0.getChildAt(i);
        int[] iArr = new int[2];
        e48Var.c.getLocationInWindow(iArr);
        ng8 ng8Var = new ng8();
        ng8Var.b = iArr[0];
        ng8Var.c = iArr[1];
        ng8Var.d = g48Var.j0;
        ImageReceiver imageReceiver = e48Var.c.getImageReceiver();
        ng8Var.a = imageReceiver;
        ng8Var.e = imageReceiver.p();
        return ng8Var;
    }

    @Override // gg8, mg8
    public final String c0() {
        return this.a.T0 == 1 ? xd6.a0("PassportDeleteSelfieAlert", null, 2131747300, new Object[0]) : xd6.a0("PassportDeleteScanAlert", null, 2131747302, new Object[0]);
    }
}
