// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tgc extends qgc {
    public l2c sign_data;
    public TLRPC.TL_userWallet wallet;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "widgetQueryTypeSignData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.wallet = TLRPC.TL_userWallet.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.sign_data = l2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(421545948);
        this.wallet.serializeToStream(outputSerializedData);
        this.sign_data.serializeToStream(outputSerializedData);
    }
}
