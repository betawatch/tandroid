package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_help_getCountriesList extends TLMethod<TLRPC.help_CountriesList> {
    public int hash;
    public String lang_code;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1935116200);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.help_CountriesList deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_CountriesList.TLdeserialize(inputSerializedData, i, z);
    }
}
