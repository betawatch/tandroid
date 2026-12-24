package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_feed_setForYouSettings extends TLMethod<TL_feed.FeedSettings> {
    public ArrayList<String> do_not_translate_langs;
    private int flags;
    public String translate_to_lang;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-567868313);
        int flag = TLObject.setFlag(this.flags, 1, this.translate_to_lang != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.do_not_translate_langs != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.translate_to_lang);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeString(outputSerializedData, this.do_not_translate_langs);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_feed.FeedSettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_feed.FeedSettings.TLdeserialize(inputSerializedData, i, z);
    }
}
