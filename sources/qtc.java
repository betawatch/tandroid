// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qtc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ Runnable d;

    public /* synthetic */ qtc(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, byte b) {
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
        ptc ptcVar = (ptc) runnable;
        switch (b) {
            case 0:
                VoIPService.lambda$startConferenceGroupCall$52(arrayList2, arrayList, ptcVar, tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$44(arrayList2, arrayList, ptcVar, tLObject, tL_error);
                break;
        }
    }
}
