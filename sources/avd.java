// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class avd extends TLObject {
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
