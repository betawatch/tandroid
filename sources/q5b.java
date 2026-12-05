// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q5b extends ij8 {
    public final /* synthetic */ bf0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public q5b(bf0 bf0Var, LinearLayout linearLayout, long j) {
        this.a = bf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // ij8, oj8
    public final boolean K() {
        return true;
    }

    @Override // ij8, oj8
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bf0 bf0Var = this.a;
        ImageReceiver imageReceiver = bf0Var.getImageReceiver();
        int[] iArr = new int[2];
        bf0Var.getLocationInWindow(iArr);
        pj8 pj8Var = new pj8();
        pj8Var.b = iArr[0];
        pj8Var.c = iArr[1];
        pj8Var.d = this.b;
        pj8Var.m = null;
        pj8Var.a = imageReceiver;
        if (z) {
            pj8Var.e = imageReceiver.p();
        }
        pj8Var.h = imageReceiver.z();
        pj8Var.f = this.c;
        pj8Var.j = 0;
        pj8Var.i = 0;
        return pj8Var;
    }
}
