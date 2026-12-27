// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sgc extends qgc {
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
