// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class msb extends esb {
    public boolean mask;
    public l8c mask_coords;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "documentAttributeSticker";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.mask = TLObject.hasFlag(readInt32, 2);
        this.alt = inputSerializedData.readString(z);
        this.stickerset = a5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.mask_coords = (l8c) TLObject.TLdeserialize("maskCoords", -1361650766 != readInt322 ? null : new l8c(), inputSerializedData, readInt322, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1662637586);
        int flag = TLObject.setFlag(this.flags, 2, this.mask);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.mask_coords != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.alt);
        this.stickerset.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.mask_coords.serializeToStream(outputSerializedData);
        }
    }
}
