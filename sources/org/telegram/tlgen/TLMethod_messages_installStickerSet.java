package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class TLMethod_messages_installStickerSet extends TLMethod<TLRPC.messages_StickerSetInstallResult> {
    public boolean archived;
    public TLRPC.InputStickerSet stickerset;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-946871200);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.archived);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.messages_StickerSetInstallResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_StickerSetInstallResult.TLdeserialize(inputSerializedData, i, z);
    }
}
