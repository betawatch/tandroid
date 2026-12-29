// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class jmf implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jmf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((iae) obj, tLObject, tL_error);
                break;
            case 1:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, tL_error);
                break;
            case 2:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((j5) obj, tLObject, tL_error);
                break;
            case 3:
                nm.h3(new tmf(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 11));
                break;
            default:
                nm.h3(new jxf((kxf) obj2, (int[]) obj, (byte) 0));
                break;
        }
    }
}
