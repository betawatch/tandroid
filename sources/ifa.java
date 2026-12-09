// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ifa implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ jfa b;

    public ifa(jfa jfaVar, Runnable runnable) {
        this.b = jfaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new zt9(this, tLObject, this.a, (byte) 16));
    }
}
