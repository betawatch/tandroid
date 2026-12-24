package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_stories_getAllStories extends TLMethod<TL_stories.stories_AllStories> {
    private int flags;
    public boolean hidden;
    public boolean next;
    public String state;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-290400731);
        int flag = TLObject.setFlag(this.flags, 2, this.next);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.hidden);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.state != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.state);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stories.stories_AllStories deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.stories_AllStories.TLdeserialize(inputSerializedData, i, z);
    }
}
