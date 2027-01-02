// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kbd extends hbd {
    public long sticker_id;
    public a5c stickerset;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoSizeStickerMarkup";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stickerset = a5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.sticker_id = inputSerializedData.readInt64(z);
        this.background_colors = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(228623102);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.sticker_id);
        Vector.serializeInt(outputSerializedData, this.background_colors);
    }
}
