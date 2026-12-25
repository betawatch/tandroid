package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class TLMethod_help_getAppUpdate extends TLMethod<TLRPC.help_AppUpdate> {
    public String source;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1378703997);
        outputSerializedData.writeString(this.source);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.help_AppUpdate deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_AppUpdate.TLdeserialize(inputSerializedData, i, z);
    }
}
