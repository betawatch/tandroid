// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d4b extends ai8 {
    public final /* synthetic */ af0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public d4b(af0 af0Var, LinearLayout linearLayout, long j) {
        this.a = af0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // ai8, gi8
    public final boolean K() {
        return true;
    }

    @Override // ai8, gi8
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        af0 af0Var = this.a;
        ImageReceiver imageReceiver = af0Var.getImageReceiver();
        int[] iArr = new int[2];
        af0Var.getLocationInWindow(iArr);
        hi8 hi8Var = new hi8();
        hi8Var.b = iArr[0];
        hi8Var.c = iArr[1];
        hi8Var.d = this.b;
        hi8Var.m = null;
        hi8Var.a = imageReceiver;
        if (z) {
            hi8Var.e = imageReceiver.p();
        }
        hi8Var.h = imageReceiver.z();
        hi8Var.f = this.c;
        hi8Var.j = 0;
        hi8Var.i = 0;
        return hi8Var;
    }
}
