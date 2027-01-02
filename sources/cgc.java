// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cgc extends bgc {
    @Override // bgc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = (inputSerializedData.readInt32(z) & (-32737)) | 16;
        this.flags = readInt32;
        this.reply_to_scheduled = TLObject.hasFlag(readInt32, 4);
        this.forum_topic = TLObject.hasFlag(this.flags, 8);
        this.reply_to_msg_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to_peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.reply_to_top_id = inputSerializedData.readInt32(z);
        }
        el9.f(this);
    }
}
