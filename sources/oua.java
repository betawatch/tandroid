// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class oua implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ TwoStepVerificationActivity c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ oua(zxa zxaVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = twoStepVerificationActivity;
        this.d = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new wua(this.b, jxbVar, this.c, tLObject, this.d));
                break;
            default:
                pm.h3(new wua(this.b, tLObject, this.c, this.d, jxbVar));
                break;
        }
    }
}
