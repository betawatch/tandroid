// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class l3b extends lh8 {
    public final /* synthetic */ ne0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public l3b(ne0 ne0Var, LinearLayout linearLayout, long j) {
        this.a = ne0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // lh8, rh8
    public final boolean K() {
        return true;
    }

    @Override // lh8, rh8
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ne0 ne0Var = this.a;
        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
        int[] iArr = new int[2];
        ne0Var.getLocationInWindow(iArr);
        sh8 sh8Var = new sh8();
        sh8Var.b = iArr[0];
        sh8Var.c = iArr[1];
        sh8Var.d = this.b;
        sh8Var.m = null;
        sh8Var.a = imageReceiver;
        if (z) {
            sh8Var.e = imageReceiver.p();
        }
        sh8Var.h = imageReceiver.z();
        sh8Var.f = this.c;
        sh8Var.j = 0;
        sh8Var.i = 0;
        return sh8Var;
    }
}
