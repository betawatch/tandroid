package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_account_getTheme extends TLMethod<TLRPC.TL_theme> {
    public String format;
    public TLRPC.InputTheme theme;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(978872812);
        outputSerializedData.writeString(this.format);
        this.theme.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_theme deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
    }
}
