// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class juf implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ juf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((jje) obj, tLObject, jxbVar);
                break;
            case 1:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, jxbVar);
                break;
            case 2:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((l5) obj, tLObject, jxbVar);
                break;
            case 3:
                pm.h3(new ouf((ss7) obj2, tLObject, obj, jxbVar, (byte) 11));
                break;
            default:
                pm.h3(new d5g((e5g) obj2, (int[]) obj, (byte) 0));
                break;
        }
    }
}
