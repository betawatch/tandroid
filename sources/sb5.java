// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class sb5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sb5(jh6 jh6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = jh6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                am.f3(new wt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                jh6 jh6Var = (jh6) obj;
                if (tLObject instanceof Vector) {
                    am.f3(new wt1((Object) jh6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ sb5(nu7 nu7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = nu7Var;
        this.c = i;
        this.b = z;
    }
}
