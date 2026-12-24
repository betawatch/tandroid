package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_account_saveSecureValue extends TLMethod<TLRPC.TL_secureValue> {
    public long secure_secret_id;
    public TLRPC.TL_inputSecureValue value;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1986010339);
        this.value.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.secure_secret_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_secureValue deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_secureValue.TLdeserialize(inputSerializedData, i, z);
    }
}
