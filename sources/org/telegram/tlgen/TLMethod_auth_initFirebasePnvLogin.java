package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_auth_initFirebasePnvLogin extends TLMethod<TLRPC.TL_auth_firebasePnvIntent> {
    public String api_hash;
    public int api_id;
    public ArrayList<Long> except_ids;
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1682904512);
        int flag = TLObject.setFlag(this.flags, 1, this.except_ids != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeLong(outputSerializedData, this.except_ids);
        }
        outputSerializedData.writeInt32(this.api_id);
        outputSerializedData.writeString(this.api_hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_auth_firebasePnvIntent deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_auth_firebasePnvIntent.TLdeserialize(inputSerializedData, i, z);
    }
}
