package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_account_saveRingtone extends TLMethod<TL_account.SavedRingtone> {
    public TLRPC.InputDocument id;
    public boolean unsave;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1038768899);
        this.id.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.unsave);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.SavedRingtone deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.SavedRingtone.TLdeserialize(inputSerializedData, i, z);
    }
}
