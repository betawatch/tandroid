// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ng2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ ng2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                ol.d3(new rc((byte) 10));
                break;
            case 2:
                ol.d3(new uj1(tL_error, b));
                break;
            case 3:
                ol.d3(new gc7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.Z6;
                break;
            case 5:
                ol.d3(new rc((byte) 10));
                break;
            case 6:
                ol.d3(new rc((byte) 10));
                break;
            case 7:
                ol.d3(new rc((byte) 10));
                break;
            case 8:
                ol.d3(new rc((byte) 10));
                break;
            case 9:
                ol.d3(new rc((byte) 10));
                break;
            case 10:
                ol.d3(new rc((byte) 10));
                break;
            case 11:
                ol.d3(new rc((byte) 10));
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
