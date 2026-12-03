// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class e4b extends bi8 {
    public final /* synthetic */ af0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public e4b(af0 af0Var, LinearLayout linearLayout, long j) {
        this.a = af0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // bi8, hi8
    public final boolean K() {
        return true;
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        af0 af0Var = this.a;
        ImageReceiver imageReceiver = af0Var.getImageReceiver();
        int[] iArr = new int[2];
        af0Var.getLocationInWindow(iArr);
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = this.b;
        ii8Var.m = null;
        ii8Var.a = imageReceiver;
        if (z) {
            ii8Var.e = imageReceiver.p();
        }
        ii8Var.h = imageReceiver.z();
        ii8Var.f = this.c;
        ii8Var.j = 0;
        ii8Var.i = 0;
        return ii8Var;
    }
}
