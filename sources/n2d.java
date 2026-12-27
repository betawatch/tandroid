// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n2d extends TLMethod {
    public boolean emojify;
    private int flags;
    public boolean proofread;
    public TLRPC.TL_textWithEntities text;
    public TL_aicompose.InputAiComposeTone tone;
    public String translate_to_lang;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ckc) TLObject.TLdeserialize("messages.composedMessageWithAI", -1864913414 != i ? null : new ckc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.composeMessageWithAI";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-622017143);
        int flag = TLObject.setFlag(this.flags, 1, this.proofread);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.emojify);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.translate_to_lang != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.tone != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.text.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.translate_to_lang);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.tone.serializeToStream(outputSerializedData);
        }
    }
}
