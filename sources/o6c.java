// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o6c extends h6c {
    public oac stickerset;
    public int thumb_version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStickerSetThumb";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stickerset = oac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.thumb_version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1652231205);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.thumb_version);
    }
}
