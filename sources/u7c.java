// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u7c extends t7c {
    public final /* synthetic */ byte a;

    public /* synthetic */ u7c(byte b) {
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
