// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class pwa extends kf8 {
    public final /* synthetic */ vf0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public pwa(vf0 vf0Var, LinearLayout linearLayout, long j) {
        this.a = vf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // kf8, qf8
    public final boolean K() {
        return true;
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vf0 vf0Var = this.a;
        ImageReceiver imageReceiver = vf0Var.getImageReceiver();
        int[] iArr = new int[2];
        vf0Var.getLocationInWindow(iArr);
        rf8 rf8Var = new rf8();
        rf8Var.b = iArr[0];
        rf8Var.c = iArr[1];
        rf8Var.d = this.b;
        rf8Var.m = null;
        rf8Var.a = imageReceiver;
        if (z) {
            rf8Var.e = imageReceiver.o();
        }
        rf8Var.h = imageReceiver.y();
        rf8Var.f = this.c;
        rf8Var.j = 0;
        rf8Var.i = 0;
        return rf8Var;
    }
}
