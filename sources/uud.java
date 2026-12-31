// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uud extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int dc;
    public byte[] public_key;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.holderDc";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.dc = inputSerializedData.readInt32(z);
        this.public_key = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-103410961);
        outputSerializedData.writeInt32(this.dc);
        outputSerializedData.writeByteArray(this.public_key);
    }
}
