package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_feed_getInterestCategories extends TLMethod<TL_feed.InterestCategories> {
    public long hash;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1166402118);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_feed.InterestCategories deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.InterestCategories.TLdeserialize(inputSerializedData, i, z);
    }
}
