// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ kx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        byte b2 = 0;
        int i = this.b;
        switch (b) {
            case 0:
                pm.h3(new lx0(i, b2));
                break;
            case 1:
                String str = LaunchActivity.I1;
                pm.h3(new r46(tLObject, i, b2));
                break;
            case 2:
                String str2 = LaunchActivity.I1;
                pm.h3(new r46(tLObject, i, (byte) 1));
                break;
            case 3:
                if (tLObject instanceof ayb) {
                    ir7.a(i, (ayb) tLObject);
                    break;
                }
                break;
            case 4:
                if (tLObject instanceof ayb) {
                    ir7.a(i, (ayb) tLObject);
                    break;
                }
                break;
            case 5:
                OpusDred.lambda$download$8(i, tLObject, jxbVar);
                break;
            case 6:
                pm.h3(new r46(i, tLObject));
                break;
            case 7:
                VoIPGroupNotification.lambda$decline$3(i, tLObject, jxbVar);
                break;
            case 8:
                if (tLObject instanceof l8d) {
                    gg7.w1(i).d4((l8d) tLObject, false);
                    break;
                }
                break;
            default:
                VoIPPreNotificationService.lambda$decline$4(i, tLObject, jxbVar);
                break;
        }
    }
}
