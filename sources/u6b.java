// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u6b extends xk8 {
    public final /* synthetic */ lf0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public u6b(lf0 lf0Var, LinearLayout linearLayout, long j) {
        this.a = lf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // xk8, dl8
    public final boolean K() {
        return true;
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lf0 lf0Var = this.a;
        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
        int[] iArr = new int[2];
        lf0Var.getLocationInWindow(iArr);
        el8 el8Var = new el8();
        el8Var.b = iArr[0];
        el8Var.c = iArr[1];
        el8Var.d = this.b;
        el8Var.m = null;
        el8Var.a = imageReceiver;
        if (z) {
            el8Var.e = imageReceiver.p();
        }
        el8Var.h = imageReceiver.z();
        el8Var.f = this.c;
        el8Var.j = 0;
        el8Var.i = 0;
        return el8Var;
    }
}
