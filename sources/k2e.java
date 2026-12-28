// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k2e extends TLMethod {
    public long effect;
    public ArrayList<TLRPC.MessageEntity> entities;
    public int flags;
    public boolean invert_media;
    public TLRPC.InputMedia media;
    public String message;
    public boolean no_webpage;
    public p5c peer;
    public t6c reply_to;
    public d7c rich_message;
    public gsc suggested_post;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.saveDraft";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1391484580);
        int flag = TLObject.setFlag(this.flags, 2, this.no_webpage);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.invert_media);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.reply_to != null);
        this.flags = flag3;
        ArrayList<TLRPC.MessageEntity> arrayList = this.entities;
        int flag4 = TLObject.setFlag(flag3, 8, (arrayList == null || arrayList.isEmpty()) ? false : true);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.media != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 256, this.suggested_post != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 512, this.rich_message != null);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.media.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt64(this.effect);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.suggested_post.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.rich_message.serializeToStream(outputSerializedData);
        }
    }
}
