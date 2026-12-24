package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TLMethod_help_getTermsOfServiceUpdate extends TLMethod<TLRPC.help_TermsOfServiceUpdate> {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(749019089);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.help_TermsOfServiceUpdate deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_TermsOfServiceUpdate.TLdeserialize(inputSerializedData, i, z);
    }
}
