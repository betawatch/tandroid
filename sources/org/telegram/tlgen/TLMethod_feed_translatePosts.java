package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
