// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s1c extends l1c {
    public q6c stickerset;
    public int thumb_version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStickerSetThumb";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stickerset = q6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.thumb_version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1652231205);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.thumb_version);
    }
}
