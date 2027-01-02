// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class goc extends boc {
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pollAnswer";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.text = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.option = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.media = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.added_by = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.date = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1266514026);
        int flag = TLObject.setFlag(this.flags, 1, this.media != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.added_by != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.text.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.option);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.added_by.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.date);
        }
    }
}
