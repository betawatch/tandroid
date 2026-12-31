// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b5c extends z4c {
    public final /* synthetic */ byte b;

    public /* synthetic */ b5c(byte b) {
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
