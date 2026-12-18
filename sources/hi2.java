// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ hi2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                cm.f3(new vc((byte) 10));
                break;
            case 2:
                cm.f3(new cl1(tL_error, b));
                break;
            case 3:
                cm.f3(new rk7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.v7;
                break;
            case 5:
                cm.f3(new vc((byte) 10));
                break;
            case 6:
                cm.f3(new vc((byte) 10));
                break;
            case 7:
                cm.f3(new vc((byte) 10));
                break;
            case 8:
                cm.f3(new vc((byte) 10));
                break;
            case 9:
                cm.f3(new vc((byte) 10));
                break;
            case 10:
                cm.f3(new vc((byte) 10));
                break;
            case 11:
                cm.f3(new vc((byte) 10));
                break;
            case 12:
                VoIPService.lambda$createGroupInstance$71(tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$callFailed$111(tLObject, tL_error);
                break;
        }
    }

    private final void a(TLObject tLObject, TLRPC.TL_error tL_error) {
    }
}
