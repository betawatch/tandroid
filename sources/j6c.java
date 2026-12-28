// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j6c extends h6c {
    public final /* synthetic */ byte b;

    public /* synthetic */ j6c(byte b) {
        this.b = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.b) {
            case 0:
                return "inputPrivacyValueAllowBots";
            case 1:
                return "inputPrivacyValueAllowPremium";
            case 2:
                return "inputPrivacyValueDisallowAll";
            case 3:
                return "inputPrivacyValueDisallowBots";
            default:
                return "inputPrivacyValueDisallowContacts";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.b) {
            case 0:
                outputSerializedData.writeInt32(1515179237);
                break;
            case 1:
                outputSerializedData.writeInt32(2009975281);
                break;
            case 2:
                outputSerializedData.writeInt32(-697604407);
                break;
            case 3:
                outputSerializedData.writeInt32(-991594219);
                break;
            default:
                outputSerializedData.writeInt32(195371015);
                break;
        }
    }
}
