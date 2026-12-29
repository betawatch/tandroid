// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sub extends mub {
    public oac new_stickerset;
    public oac prev_stickerset;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionChangeEmojiStickerSet";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_stickerset = oac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_stickerset = oac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1188577451);
        this.prev_stickerset.serializeToStream(outputSerializedData);
        this.new_stickerset.serializeToStream(outputSerializedData);
    }
}
