// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class t4f implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t4f(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new cva(this.b, (Object) tLObject, (String) this.c, this.d, (byte) 17));
                break;
            case 1:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (jxbVar != null) {
                    pm.h3(new mwe((Object) twoStepVerificationActivity, (Object) jxbVar, (byte) 20));
                    break;
                } else {
                    Utilities.e.b(new cva((Object) twoStepVerificationActivity, (Object) bArr, tLObject, (Object) bArr2, (byte) 21));
                    break;
                }
            case 2:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((znc) this.c, (vje) this.d, tLObject, jxbVar);
                break;
            case 3:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (ruf) this.d, tLObject, jxbVar);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) this.b, (ArrayList) this.c, (ruf) this.d, tLObject, jxbVar);
                break;
        }
    }
}
