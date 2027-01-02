// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class huf implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ huf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((rje) obj, tLObject, bvbVar);
                break;
            case 1:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, bvbVar);
                break;
            case 2:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((l5) obj, tLObject, bvbVar);
                break;
            case 3:
                pm.h3(new muf((fq7) obj2, tLObject, obj, bvbVar, (byte) 11));
                break;
            default:
                pm.h3(new i2g((d0f) obj2, (int[]) obj, (byte) 2));
                break;
        }
    }
}
