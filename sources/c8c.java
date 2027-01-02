// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class c8c extends v7c {
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "keyboardInlineButton";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1024)) {
            this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.text = inputSerializedData.readString(z);
        this.type = bxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(297902882);
        int flag = TLObject.setFlag(this.flags, 1024, this.style != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.style.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.text);
        this.type.serializeToStream(outputSerializedData);
    }
}
