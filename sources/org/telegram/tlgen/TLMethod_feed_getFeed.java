package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_feed_getFeed extends TLMethod<TL_feed.FeedMessages> {
    public int add_offset;
    public int filter_id;
    private int flags;
    public long hash;
    public int limit;
    public TL_feed.FeedPosition max_position;
    public TL_feed.FeedPosition min_position;
    public TL_feed.FeedPosition offset_position;
    public boolean offset_to_max_read;
    public TL_feed.FeedSourcesSettings settings;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1679650959);
        int flag = TLObject.setFlag(this.flags, 8, this.offset_to_max_read);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.settings != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.offset_position != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.max_position != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4, this.min_position != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.filter_id);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.settings.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.offset_position.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.add_offset);
        outputSerializedData.writeInt32(this.limit);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.max_position.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.min_position.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_feed.FeedMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.FeedMessages.TLdeserialize(inputSerializedData, i, z);
    }
}
