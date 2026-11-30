// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g2b extends gg8 {
    public final /* synthetic */ de0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public g2b(de0 de0Var, LinearLayout linearLayout, long j) {
        this.a = de0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // gg8, mg8
    public final boolean K() {
        return true;
    }

    @Override // gg8, mg8
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        de0 de0Var = this.a;
        ImageReceiver imageReceiver = de0Var.getImageReceiver();
        int[] iArr = new int[2];
        de0Var.getLocationInWindow(iArr);
        ng8 ng8Var = new ng8();
        ng8Var.b = iArr[0];
        ng8Var.c = iArr[1];
        ng8Var.d = this.b;
        ng8Var.m = null;
        ng8Var.a = imageReceiver;
        if (z) {
            ng8Var.e = imageReceiver.p();
        }
        ng8Var.h = imageReceiver.z();
        ng8Var.f = this.c;
        ng8Var.j = 0;
        ng8Var.i = 0;
        return ng8Var;
    }
}
