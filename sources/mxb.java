// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mxb extends bxb {
    public g6c bot;
    private int flags;
    public String fwd_text;
    public boolean request_write_access;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputInlineButtonTypeUrlAuth";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.request_write_access = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.fwd_text = inputSerializedData.readString(z);
        }
        this.url = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.bot = g6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1721647948);
        int flag = TLObject.setFlag(this.flags, 1, this.request_write_access);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.fwd_text != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.bot != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.fwd_text);
        }
        outputSerializedData.writeString(this.url);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.bot.serializeToStream(outputSerializedData);
        }
    }
}
