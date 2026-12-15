// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g8b extends sl8 {
    public final /* synthetic */ mf0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public g8b(mf0 mf0Var, LinearLayout linearLayout, long j) {
        this.a = mf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // sl8, yl8
    public final boolean K() {
        return true;
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var = this.a;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        zl8 zl8Var = new zl8();
        zl8Var.b = iArr[0];
        zl8Var.c = iArr[1];
        zl8Var.d = this.b;
        zl8Var.m = null;
        zl8Var.a = imageReceiver;
        if (z) {
            zl8Var.e = imageReceiver.p();
        }
        zl8Var.h = imageReceiver.z();
        zl8Var.f = this.c;
        zl8Var.j = 0;
        zl8Var.i = 0;
        return zl8Var;
    }
}
