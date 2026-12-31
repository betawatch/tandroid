// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class et6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ jh0 d;

    public /* synthetic */ et6(jh0 jh0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = jh0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        jh0 jh0Var = this.d;
        switch (b) {
            case 0:
                pm.h3(new q71((cw6) jh0Var, tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                pm.h3(new q71((gg7) jh0Var, tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
