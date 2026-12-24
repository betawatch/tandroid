package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_auth_acceptLoginToken extends TLMethod<TLRPC.TL_authorization> {
    public byte[] token;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-392909491);
        outputSerializedData.writeByteArray(this.token);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_authorization deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_authorization.TLdeserialize(inputSerializedData, i, z);
    }
}
