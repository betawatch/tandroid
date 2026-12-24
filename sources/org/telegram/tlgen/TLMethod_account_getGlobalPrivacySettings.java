package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_account_getGlobalPrivacySettings extends TLMethod<TLRPC.GlobalPrivacySettings> {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-349483786);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.GlobalPrivacySettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.GlobalPrivacySettings.TLdeserialize(inputSerializedData, i, z);
    }
}
