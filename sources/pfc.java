// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pfc extends x9c {
    public TLRPC.EmojiStatus emoji_status;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateUserEmojiStatus";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.emoji_status = TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(674706841);
        outputSerializedData.writeInt64(this.user_id);
        this.emoji_status.serializeToStream(outputSerializedData);
    }
}
