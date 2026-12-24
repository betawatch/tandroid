package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_messages_getDefaultHistoryTTL extends TLMethod<TLRPC.TL_defaultHistoryTTL> {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1703637384);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_defaultHistoryTTL deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_defaultHistoryTTL.TLdeserialize(inputSerializedData, i, z);
    }
}
