// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u7d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int date_connected;
    public String key_last4;
    public String provider;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "agent.providerKey";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.provider = inputSerializedData.readString(z);
        this.key_last4 = inputSerializedData.readString(z);
        this.date_connected = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2018344464);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.key_last4);
        outputSerializedData.writeInt32(this.date_connected);
    }
}
