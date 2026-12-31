// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gbd extends dbd {
    public long sticker_id;
    public q6c stickerset;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoSizeStickerMarkup";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stickerset = q6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
