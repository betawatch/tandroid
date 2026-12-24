// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class aib extends wt8 {
    public final /* synthetic */ yg0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public aib(yg0 yg0Var, LinearLayout linearLayout, long j) {
        this.a = yg0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // wt8, cu8
    public final boolean K() {
        return true;
    }

    @Override // wt8, cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yg0 yg0Var = this.a;
        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
        int[] iArr = new int[2];
        yg0Var.getLocationInWindow(iArr);
        du8 du8Var = new du8();
        du8Var.b = iArr[0];
        du8Var.c = iArr[1];
        du8Var.d = this.b;
        du8Var.m = null;
        du8Var.a = imageReceiver;
        if (z) {
            du8Var.e = imageReceiver.o();
        }
        du8Var.h = imageReceiver.y();
        du8Var.f = this.c;
        du8Var.j = 0;
        du8Var.i = 0;
        return du8Var;
    }
}
