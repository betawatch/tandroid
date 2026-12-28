// default package

import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag1 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ ag1(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        byte b2 = 10;
        switch (this.a) {
            case 0:
                Paint paint = mg1.L;
                break;
            case 1:
                int i = mb2.m3;
                break;
            case 2:
                break;
            case 3:
                nm.h3(new sd(b2));
                break;
            case 4:
                nm.h3(new jk1(tL_error, b));
                break;
            case 5:
                nm.h3(new tf7(tLObject, b));
                break;
            case 6:
                RectF rectF = ProfileActivity.o7;
                break;
            case 7:
                nm.h3(new sd(b2));
                break;
            case 8:
                nm.h3(new sd(b2));
                break;
            case 9:
                nm.h3(new sd(b2));
                break;
            case 10:
                nm.h3(new sd(b2));
                break;
            case 11:
                nm.h3(new sd(b2));
                break;
            case 12:
                nm.h3(new sd(b2));
                break;
            case 13:
                nm.h3(new sd(b2));
                break;
            case 14:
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
