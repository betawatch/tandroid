// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class klc extends TLObject {
    public TLRPC.TL_textWithEntities diff_text;
    private int flags;
    public TLRPC.TL_textWithEntities result_text;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.composedMessageWithAI";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.result_text = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.diff_text = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1864913414);
        int flag = TLObject.setFlag(this.flags, 1, this.diff_text != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.result_text.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.diff_text.serializeToStream(outputSerializedData);
        }
    }
}
