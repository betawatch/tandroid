package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TL_forum {
    private TL_forum() {
    }

    /* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
    public static class TL_messages_getForumTopics extends TLMethod<TLRPC.TL_messages_forumTopics> {
        public static final int constructor = -963894886;
        public Boolean closed;
        public Long icon_emoji_id;
        public int limit;
        public int offset_date;
        public int offset_id;
        public int offset_topic;
        public TLRPC.InputPeer peer;
        public String q;

        @Override // org.telegram.tgnet.TLObject
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(constructor);
            int flag = TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(0, 1, this.q != null), 2, this.icon_emoji_id != null), 4, this.closed != null);
            outputSerializedData.writeInt32(flag);
            this.peer.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(flag, 1)) {
                outputSerializedData.writeString(this.q);
            }
            if (TLObject.hasFlag(flag, 2)) {
                outputSerializedData.writeInt64(this.icon_emoji_id.longValue());
            }
            if (TLObject.hasFlag(flag, 4)) {
                outputSerializedData.writeBool(this.closed.booleanValue());
            }
            outputSerializedData.writeInt32(this.offset_date);
            outputSerializedData.writeInt32(this.offset_id);
            outputSerializedData.writeInt32(this.offset_topic);
            outputSerializedData.writeInt32(this.limit);
        }

        @Override // org.telegram.tgnet.TLMethod
        public TLRPC.TL_messages_forumTopics deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
            return TLRPC.TL_messages_forumTopics.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
