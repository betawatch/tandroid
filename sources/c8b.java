// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c8b extends ol8 {
    public final /* synthetic */ mf0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public c8b(mf0 mf0Var, LinearLayout linearLayout, long j) {
        this.a = mf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // ol8, ul8
    public final boolean K() {
        return true;
    }

    @Override // ol8, ul8
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var = this.a;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        vl8 vl8Var = new vl8();
        vl8Var.b = iArr[0];
        vl8Var.c = iArr[1];
        vl8Var.d = this.b;
        vl8Var.m = null;
        vl8Var.a = imageReceiver;
        if (z) {
            vl8Var.e = imageReceiver.p();
        }
        vl8Var.h = imageReceiver.z();
        vl8Var.f = this.c;
        vl8Var.j = 0;
        vl8Var.i = 0;
        return vl8Var;
    }
}
