// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aac extends r9c {
    public String slug;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "mediaAreaStarGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = s9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.slug = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1468491885);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.slug);
    }
}
