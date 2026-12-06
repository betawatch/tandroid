// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class j20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l30 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ j20(l30 l30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = l30Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        nvb nvbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) l30Var.b;
                nvbVar = l30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) l30Var.b;
                nvbVar = l30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) l30Var.b;
                nvbVar = l30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) l30Var.b;
                nvbVar = l30Var.H0;
                break;
        }
        er8.u(frameLayout, nvbVar, tL_error, false);
    }
}
