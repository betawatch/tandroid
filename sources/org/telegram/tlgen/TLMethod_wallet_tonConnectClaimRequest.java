package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class TLMethod_wallet_tonConnectClaimRequest extends TLMethod<TLRPC.Bool> {
    public String app_request_id;
    public byte[] challenge_answer;
    public boolean declined;
    private int flags;
    public int msg_id;
    public long session_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1723169601);
        int flag = TLObject.setFlag(this.flags, 2, this.declined);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.challenge_answer != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.session_id);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeString(this.app_request_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.challenge_answer);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
