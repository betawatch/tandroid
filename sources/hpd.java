// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class hpd extends dpd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.stickerSet";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.set = rzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.packs = Vector.deserialize(inputSerializedData, new zgc((byte) 16), z);
        this.keywords = Vector.deserialize(inputSerializedData, new zgc((byte) 17), z);
        this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1846886166);
        this.set.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.packs);
        Vector.serialize(outputSerializedData, this.keywords);
        Vector.serialize(outputSerializedData, this.documents);
    }
}
