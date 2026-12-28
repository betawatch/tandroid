// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oub extends nub {
    public final /* synthetic */ byte a;

    public /* synthetic */ oub(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "channelParticipantsAdmins";
            case 1:
                return "channelParticipantsBanned";
            case 2:
                return "channelParticipantsKicked";
            default:
                return "channelParticipantsRecent";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 1:
                this.q = inputSerializedData.readString(z);
                break;
            case 2:
                this.q = inputSerializedData.readString(z);
                break;
            default:
                super.readParams(inputSerializedData, z);
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1268741783);
                break;
            case 1:
                outputSerializedData.writeInt32(338142689);
                outputSerializedData.writeString(this.q);
                break;
            case 2:
                outputSerializedData.writeInt32(-1548400251);
                outputSerializedData.writeString(this.q);
                break;
            default:
                outputSerializedData.writeInt32(-566281095);
                break;
        }
    }
}
