// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uhb extends st8 {
    public final /* synthetic */ vg0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public uhb(vg0 vg0Var, LinearLayout linearLayout, long j) {
        this.a = vg0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // st8, yt8
    public final boolean K() {
        return true;
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vg0 vg0Var = this.a;
        ImageReceiver imageReceiver = vg0Var.getImageReceiver();
        int[] iArr = new int[2];
        vg0Var.getLocationInWindow(iArr);
        zt8 zt8Var = new zt8();
        zt8Var.b = iArr[0];
        zt8Var.c = iArr[1];
        zt8Var.d = this.b;
        zt8Var.m = null;
        zt8Var.a = imageReceiver;
        if (z) {
            zt8Var.e = imageReceiver.o();
        }
        zt8Var.h = imageReceiver.y();
        zt8Var.f = this.c;
        zt8Var.j = 0;
        zt8Var.i = 0;
        return zt8Var;
    }
}
