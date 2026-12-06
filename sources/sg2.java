// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class sg2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ sg2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                ul.e3(new uc((byte) 10));
                break;
            case 2:
                ul.e3(new ak1(tL_error, b));
                break;
            case 3:
                ul.e3(new fd7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.s7;
                break;
            case 5:
                ul.e3(new uc((byte) 10));
                break;
            case 6:
                ul.e3(new uc((byte) 10));
                break;
            case 7:
                ul.e3(new uc((byte) 10));
                break;
            case 8:
                ul.e3(new uc((byte) 10));
                break;
            case 9:
                ul.e3(new uc((byte) 10));
                break;
            case 10:
                ul.e3(new uc((byte) 10));
                break;
            case 11:
                ul.e3(new uc((byte) 10));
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
