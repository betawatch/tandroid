package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_feed_getForYou extends TLMethod<TL_feed.ForYouFeed> {
    private int flags;
    public int limit;
    public String query;
    public boolean refresh;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(867755499);
        int flag = TLObject.setFlag(this.flags, 2, this.refresh);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.query != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.query);
        }
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_feed.ForYouFeed deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.ForYouFeed.TLdeserialize(inputSerializedData, i, z);
    }
}
