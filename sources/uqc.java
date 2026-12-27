// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class uqc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String trait_type;
    public String value;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.nftAttribute";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.trait_type = inputSerializedData.readString(z);
        this.value = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1277096206);
        outputSerializedData.writeString(this.trait_type);
        outputSerializedData.writeString(this.value);
    }
}
