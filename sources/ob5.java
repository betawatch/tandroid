// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ob5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ob5(rf6 rf6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = rf6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                pm.h3(new vs1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                rf6 rf6Var = (rf6) obj;
                if (tLObject instanceof Vector) {
                    pm.h3(new vs1((Object) rf6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, jxbVar);
                break;
        }
    }

    public /* synthetic */ ob5(ss7 ss7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = ss7Var;
        this.c = i;
        this.b = z;
    }
}
