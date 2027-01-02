// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class foc extends boc {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPollAnswer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.text = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.input_media = c1c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(429911446);
        int flag = TLObject.setFlag(this.flags, 1, this.input_media != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.text.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.input_media.serializeToStream(outputSerializedData);
        }
    }
}
