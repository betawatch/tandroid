// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sdd extends pdd {
    public nub sign_data;
    public dad wallet;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "widgetQueryTypeSignData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.wallet = (dad) TLObject.TLdeserialize("userWallet", 1162684215 != readInt32 ? null : new dad(), inputSerializedData, readInt32, z);
        this.sign_data = nub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(421545948);
        this.wallet.serializeToStream(outputSerializedData);
        this.sign_data.serializeToStream(outputSerializedData);
    }
}
