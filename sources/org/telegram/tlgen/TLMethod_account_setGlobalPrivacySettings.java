package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_account_setGlobalPrivacySettings extends TLMethod<TLRPC.GlobalPrivacySettings> {
    public TLRPC.GlobalPrivacySettings settings;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(517647042);
        this.settings.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.GlobalPrivacySettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.GlobalPrivacySettings.TLdeserialize(inputSerializedData, i, z);
    }
}
