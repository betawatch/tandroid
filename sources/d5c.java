// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d5c extends c5c {
    public final /* synthetic */ byte a;

    public /* synthetic */ d5c(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputNotifyBroadcasts";
            case 1:
                return "inputNotifyChats";
            default:
                return "inputNotifyUsers";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1311015810);
                break;
            case 1:
                outputSerializedData.writeInt32(1251338318);
                break;
            default:
                outputSerializedData.writeInt32(423314455);
                break;
        }
    }
}
