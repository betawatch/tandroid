// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r6c extends TLObject {
    public c1c document;
    public String emoji;
    public int flags;
    public String keywords;
    public q9c mask_coords;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStickerSetItem";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.document = c1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.emoji = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.mask_coords = (q9c) TLObject.TLdeserialize("maskCoords", -1361650766 != readInt32 ? null : new q9c(), inputSerializedData, readInt32, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.keywords = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(853188252);
        int flag = TLObject.setFlag(this.flags, 2, this.keywords != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.document.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.emoji);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.mask_coords.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.keywords);
        }
    }
}
