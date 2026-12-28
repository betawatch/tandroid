// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kxc extends zsc {
    public int filter_id;
    private int flags;
    public l0c max_position;
    public int unread_count;
    public int unread_muted_count;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateReadFeed";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.filter_id = inputSerializedData.readInt32(z);
        this.max_position = l0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.unread_count = inputSerializedData.readInt32(z);
            this.unread_muted_count = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1951948721);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.filter_id);
        this.max_position.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.unread_count);
            outputSerializedData.writeInt32(this.unread_muted_count);
        }
    }
}
