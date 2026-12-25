package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_bots_getPreviewInfo extends TLMethod<TL_bots.previewInfo> {
    public TLRPC.InputUser bot;
    public String lang_code;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1111143341);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.lang_code);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_bots.previewInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_bots.previewInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
