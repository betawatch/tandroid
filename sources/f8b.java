// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f8b extends rl8 {
    public final /* synthetic */ mf0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public f8b(mf0 mf0Var, LinearLayout linearLayout, long j) {
        this.a = mf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // rl8, xl8
    public final boolean K() {
        return true;
    }

    @Override // rl8, xl8
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var = this.a;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        yl8 yl8Var = new yl8();
        yl8Var.b = iArr[0];
        yl8Var.c = iArr[1];
        yl8Var.d = this.b;
        yl8Var.m = null;
        yl8Var.a = imageReceiver;
        if (z) {
            yl8Var.e = imageReceiver.p();
        }
        yl8Var.h = imageReceiver.z();
        yl8Var.f = this.c;
        yl8Var.j = 0;
        yl8Var.i = 0;
        return yl8Var;
    }
}
