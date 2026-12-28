// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a5d extends TLObject {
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
