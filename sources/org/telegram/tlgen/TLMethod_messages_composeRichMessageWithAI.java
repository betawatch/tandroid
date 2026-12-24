package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_messages_composeRichMessageWithAI extends TLMethod<TLRPC.TL_composedRichMessageWithAI> {
    public boolean emojify;
    private int flags;
    public boolean proofread;
    public TL_iv.TL_inputRichMessage text;
    public TL_aicompose.InputAiComposeTone tone;
    public String translate_to_lang;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1921325393);
        int flag = TLObject.setFlag(this.flags, 1, this.proofread);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.emojify);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.text != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.translate_to_lang != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4, this.tone != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.text.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.translate_to_lang);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.tone.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_composedRichMessageWithAI deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_composedRichMessageWithAI.TLdeserialize(inputSerializedData, i, z);
    }
}
