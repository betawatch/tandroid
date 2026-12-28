// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class crb extends tqb {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botInlineMessageRichMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 4)) {
            this.reply_markup = TLRPC.ReplyMarkup.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.rich_message = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(174161531);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reply_markup.serializeToStream(outputSerializedData);
        }
        this.rich_message.serializeToStream(outputSerializedData);
    }
}
