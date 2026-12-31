// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ohc extends jhc {
    @Override // jhc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-16385);
        this.flags = readInt32;
        this.reply_to_scheduled = TLObject.hasFlag(readInt32, 4);
        this.forum_topic = TLObject.hasFlag(this.flags, 8);
        this.quote = TLObject.hasFlag(this.flags, 512);
        this.reply_to_ephemeral = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_to_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to_peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.reply_from = jfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.reply_media = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_top_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.quote_text = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.quote_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.quote_offset = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.todo_item_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.poll_option = inputSerializedData.readByteArray(z);
        }
        kp9.f(this);
    }
}
