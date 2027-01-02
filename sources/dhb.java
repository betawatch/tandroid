// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dhb extends sgb {
    private int flags;
    public prc rich_message;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botInlineMessageRichMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 4)) {
            this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.rich_message = prc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(174161531);
        int flag = TLObject.setFlag(this.flags, 4, this.reply_markup != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        this.rich_message.serializeToStream(outputSerializedData);
    }
}
