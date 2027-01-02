// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jxb extends bxb {
    public int button_id;
    private int flags;
    public String fwd_text;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inlineButtonTypeUrlAuth";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.fwd_text = inputSerializedData.readString(z);
        }
        this.url = inputSerializedData.readString(z);
        this.button_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1076875870);
        int flag = TLObject.setFlag(this.flags, 1, this.fwd_text != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.fwd_text);
        }
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt32(this.button_id);
    }
}
