// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a7c extends v6c {
    @Override // v6c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-257);
        this.reply_to_msg_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.top_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_peer_id = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.quote_text = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.quote_entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.quote_offset = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.monoforum_peer_id = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.todo_item_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.poll_option = inputSerializedData.readByteArray(z);
        }
    }
}
