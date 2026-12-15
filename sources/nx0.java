// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ nx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 0;
        int i = this.b;
        switch (b) {
            case 0:
                bm.f3(new ox0(i, b2));
                break;
            case 1:
                String str = LaunchActivity.D1;
                bm.f3(new r76(tLObject, i, b2));
                break;
            case 2:
                String str2 = LaunchActivity.D1;
                bm.f3(new r76(tLObject, i, (byte) 1));
                break;
            case 3:
                if (tLObject instanceof TL_feed.FeedSettings) {
                    hu7.a(i, (TL_feed.FeedSettings) tLObject);
                    break;
                }
                break;
            case 4:
                if (tLObject instanceof TL_feed.FeedSettings) {
                    hu7.a(i, (TL_feed.FeedSettings) tLObject);
                    break;
                }
                break;
            case 5:
                OpusDred.lambda$download$8(i, tLObject, tL_error);
                break;
            case 6:
                bm.f3(new r76(i, tLObject));
                break;
            case 7:
                VoIPGroupNotification.lambda$decline$3(i, tLObject, tL_error);
                break;
            case 8:
                if (tLObject instanceof TLRPC.TL_updates) {
                    oj7.s1(i).Z3((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            default:
                VoIPPreNotificationService.lambda$decline$4(i, tLObject, tL_error);
                break;
        }
    }
}
