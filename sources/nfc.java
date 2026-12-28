// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nfc extends mfc {
    public byte[] option;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messagePeerVote";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.option = inputSerializedData.readByteArray(z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228133028);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.option);
        outputSerializedData.writeInt32(this.date);
    }
}
