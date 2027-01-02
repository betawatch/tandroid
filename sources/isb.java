// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class isb extends esb {
    public boolean free;
    public boolean text_color;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "documentAttributeCustomEmoji";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.free = TLObject.hasFlag(readInt32, 1);
        this.text_color = TLObject.hasFlag(this.flags, 2);
        this.alt = inputSerializedData.readString(z);
        this.stickerset = a5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-48981863);
        int flag = TLObject.setFlag(this.flags, 1, this.free);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.text_color);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.alt);
        this.stickerset.serializeToStream(outputSerializedData);
    }
}
