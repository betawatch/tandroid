// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class jtc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ Runnable d;

    public /* synthetic */ jtc(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, byte b) {
        this.a = b;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Runnable runnable = this.d;
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = this.b;
        itc itcVar = (itc) runnable;
        switch (b) {
            case 0:
                VoIPService.lambda$startConferenceGroupCall$52(arrayList2, arrayList, itcVar, tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$44(arrayList2, arrayList, itcVar, tLObject, tL_error);
                break;
        }
    }
}
