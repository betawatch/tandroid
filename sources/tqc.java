// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tqc extends TLObject {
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
