// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class k2c extends h2c {
    public int msg_id;
    public p5c peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputChannelFromMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.channel_id = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1536380829);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt64(this.channel_id);
    }
}
