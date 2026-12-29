// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rlc extends plc {
    public final /* synthetic */ byte a;

    public /* synthetic */ rlc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "phoneCallDiscardReasonDisconnect";
            default:
                return "phoneCallDiscardReasonHangup";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-527056480);
                break;
            default:
                outputSerializedData.writeInt32(1471006352);
                break;
        }
    }
}
