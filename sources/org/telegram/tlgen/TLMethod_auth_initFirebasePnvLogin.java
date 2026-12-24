package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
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
