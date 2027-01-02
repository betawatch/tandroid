// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ gx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        byte b2 = 0;
        int i = this.b;
        switch (b) {
            case 0:
                pm.h3(new hx0(i, b2));
                break;
            case 1:
                String str = LaunchActivity.I1;
                pm.h3(new n26(tLObject, i, b2));
                break;
            case 2:
                String str2 = LaunchActivity.I1;
                pm.h3(new n26(tLObject, i, (byte) 1));
                break;
            case 3:
                if (tLObject instanceof svb) {
                    vo7.a(i, (svb) tLObject);
                    break;
                }
                break;
            case 4:
                if (tLObject instanceof svb) {
                    vo7.a(i, (svb) tLObject);
                    break;
                }
                break;
            case 5:
                OpusDred.lambda$download$8(i, tLObject, bvbVar);
                break;
            case 6:
                pm.h3(new n26(i, tLObject));
                break;
            case 7:
                VoIPGroupNotification.lambda$decline$3(i, tLObject, bvbVar);
                break;
            case 8:
                if (tLObject instanceof p8d) {
                    rd7.w1(i).d4((p8d) tLObject, false);
                    break;
                }
                break;
            default:
                VoIPPreNotificationService.lambda$decline$4(i, tLObject, bvbVar);
                break;
        }
    }
}
