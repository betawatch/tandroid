// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b5c extends TLObject {
    public hzb document;
    public String emoji;
    public int flags;
    public String keywords;
    public l8c mask_coords;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStickerSetItem";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.document = hzb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.emoji = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.mask_coords = (l8c) TLObject.TLdeserialize("maskCoords", -1361650766 != readInt32 ? null : new l8c(), inputSerializedData, readInt32, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.keywords = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(853188252);
        int flag = TLObject.setFlag(this.flags, 1, this.mask_coords != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.keywords != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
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
