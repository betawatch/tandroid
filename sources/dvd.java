// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class dvd extends TLObject {
    public byte[] body;
    public String destination;
    public long value;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "walletStakingPrepared";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.destination = inputSerializedData.readString(z);
        this.value = inputSerializedData.readInt64(z);
        this.body = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1050820527);
        outputSerializedData.writeString(this.destination);
        outputSerializedData.writeInt64(this.value);
        outputSerializedData.writeByteArray(this.body);
    }
}
