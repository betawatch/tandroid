// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j8b extends ul8 {
    public final /* synthetic */ mf0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public j8b(mf0 mf0Var, LinearLayout linearLayout, long j) {
        this.a = mf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // ul8, am8
    public final boolean K() {
        return true;
    }

    @Override // ul8, am8
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var = this.a;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        bm8 bm8Var = new bm8();
        bm8Var.b = iArr[0];
        bm8Var.c = iArr[1];
        bm8Var.d = this.b;
        bm8Var.m = null;
        bm8Var.a = imageReceiver;
        if (z) {
            bm8Var.e = imageReceiver.p();
        }
        bm8Var.h = imageReceiver.z();
        bm8Var.f = this.c;
        bm8Var.j = 0;
        bm8Var.i = 0;
        return bm8Var;
    }
}
