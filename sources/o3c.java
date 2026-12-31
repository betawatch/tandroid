// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o3c extends v2c {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaUploadedPhoto";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.spoiler = TLObject.hasFlag(readInt32, 4);
        this.live_photo = TLObject.hasFlag(this.flags, 8);
        this.file = k1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.stickers = Vector.deserialize(inputSerializedData, new nkb((byte) 15), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.video = c1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2105767386);
        int flag = TLObject.setFlag(this.flags, 4, this.spoiler);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.live_photo);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.file.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.stickers);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.video.serializeToStream(outputSerializedData);
        }
    }
}
