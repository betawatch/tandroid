// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g1b extends if8 {
    public final /* synthetic */ df0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public g1b(df0 df0Var, LinearLayout linearLayout, long j) {
        this.a = df0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // if8, of8
    public final boolean K() {
        return true;
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        df0 df0Var = this.a;
        ImageReceiver imageReceiver = df0Var.getImageReceiver();
        int[] iArr = new int[2];
        df0Var.getLocationInWindow(iArr);
        pf8 pf8Var = new pf8();
        pf8Var.b = iArr[0];
        pf8Var.c = iArr[1];
        pf8Var.d = this.b;
        pf8Var.m = null;
        pf8Var.a = imageReceiver;
        if (z) {
            pf8Var.e = imageReceiver.p();
        }
        pf8Var.h = imageReceiver.z();
        pf8Var.f = this.c;
        pf8Var.j = 0;
        pf8Var.i = 0;
        return pf8Var;
    }
}
