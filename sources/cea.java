// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cea implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ dea b;

    public cea(dea deaVar, Runnable runnable) {
        this.b = deaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new ts9(this, tLObject, this.a, (byte) 16));
    }
}
