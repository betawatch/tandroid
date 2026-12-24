package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TLMethod_phone_requestCall extends TLMethod<TL_phone.TL_phone_phoneCall> {
    private int flags;
    public byte[] g_a_hash;
    public TL_phone.PhoneCallProtocol protocol;
    public int random_id;
    public TLRPC.InputUser user_id;
    public boolean video;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1124046573);
        int flag = TLObject.setFlag(this.flags, 1, this.video);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.random_id);
        outputSerializedData.writeByteArray(this.g_a_hash);
        this.protocol.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_phone.TL_phone_phoneCall deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.TL_phone_phoneCall.TLdeserialize(inputSerializedData, i, z);
    }
}
