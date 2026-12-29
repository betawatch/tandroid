// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class h30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j40 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ h30(j40 j40Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        ule uleVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) j40Var.b;
                uleVar = j40Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) j40Var.b;
                uleVar = j40Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) j40Var.b;
                uleVar = j40Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) j40Var.b;
                uleVar = j40Var.K0;
                break;
        }
        nu8.v(frameLayout, uleVar, tL_error, false);
    }
}
