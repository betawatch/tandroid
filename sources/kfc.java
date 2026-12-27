// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kfc extends ifc {
    public String msg_hash;
    public TLRPC.TL_userWallet wallet;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "widgetQueryTypeSentTransaction";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.wallet = TLRPC.TL_userWallet.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_hash = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-12897356);
        this.wallet.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.msg_hash);
    }
}
