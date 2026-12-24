package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_feed_setSelectedTab extends TLMethod<TL_feed.FeedSettings> {
    public boolean open_added;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-64824360);
        outputSerializedData.writeBool(this.open_added);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_feed.FeedSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.FeedSettings.TLdeserialize(inputSerializedData, i, z);
    }
}
