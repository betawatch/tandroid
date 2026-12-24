package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_aicompose_createTone extends TLMethod<TL_aicompose.AiComposeTone> {
    public boolean display_author;
    public long emoji_id;
    private int flags;
    public String prompt;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1252538643);
        int flag = TLObject.setFlag(this.flags, 1, this.display_author);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.emoji_id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.prompt);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_aicompose.AiComposeTone deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_aicompose.AiComposeTone.TLdeserialize(inputSerializedData, i, z);
    }
}
