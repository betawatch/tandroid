package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public class TLMethod_stories_createAlbum extends TLMethod<TL_stories.TL_storyAlbum> {
    public TLRPC.InputPeer peer;
    public ArrayList<Integer> stories = new ArrayList<>();
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1553754395);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        Vector.serializeInt(outputSerializedData, this.stories);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stories.TL_storyAlbum deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories.TL_storyAlbum.TLdeserialize(inputSerializedData, i, z);
    }
}
