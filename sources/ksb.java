// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ksb extends esb {
    public x7c new_stickerset;
    public x7c prev_stickerset;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionChangeEmojiStickerSet";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_stickerset = x7c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_stickerset = x7c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1188577451);
        this.prev_stickerset.serializeToStream(outputSerializedData);
        this.new_stickerset.serializeToStream(outputSerializedData);
    }
}
