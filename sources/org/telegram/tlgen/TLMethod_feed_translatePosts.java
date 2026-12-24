package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_feed_translatePosts extends TLMethod<TLRPC.TL_messages_translateResult> {
    public ArrayList<TL_feed.InputFeedPost> posts = new ArrayList<>();
    public String to_lang;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-422086306);
        Vector.serialize(outputSerializedData, this.posts);
        outputSerializedData.writeString(this.to_lang);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_translateResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_translateResult.TLdeserialize(inputSerializedData, i, z);
    }
}
