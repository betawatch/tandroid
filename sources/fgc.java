// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class fgc extends mfc {
    public static final int constructor = -501814429;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageMediaPhoto";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.spoiler = TLObject.hasFlag(readInt32, 8);
        this.live_photo = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.flags & 1) == 0) {
            this.photo = new TLRPC.TL_photoEmpty();
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 8, this.spoiler);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.live_photo);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.document.serializeToStream(outputSerializedData);
        }
    }
}
