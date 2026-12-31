// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aba implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ bba b;

    public aba(bba bbaVar, Runnable runnable) {
        this.b = bbaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        pm.h3(new yy8(this, tLObject, this.a, (byte) 28));
    }
}
