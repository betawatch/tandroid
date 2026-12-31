// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class mmc extends vjc {
    public static final int constructor = -1738178803;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "page";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.part = TLObject.hasFlag(readInt32, 1);
        this.rtl = TLObject.hasFlag(this.flags, 2);
        this.v2 = TLObject.hasFlag(this.flags, 4);
        this.url = inputSerializedData.readString(z);
        this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
        this.photos = Vector.deserialize(inputSerializedData, new une((byte) 15), z);
        this.documents = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.views = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.part);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.rtl);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.v2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.url);
        Vector.serialize(outputSerializedData, this.blocks);
        Vector.serialize(outputSerializedData, this.photos);
        Vector.serialize(outputSerializedData, this.documents);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.views);
        }
    }
}
