package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class TLMethod_wallet_sendTransfer extends TLMethod<TLRPC.Updates> {
    public byte[] data_gasless;
    public byte[] data_normal;
    private int flags;
    public String gaslessMessageBodyHash;
    public String normalMessageBodyHash;
    public long random_id;
    public TLRPC.InputUser user_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-639247902);
        int flag = TLObject.setFlag(this.flags, 1, this.data_gasless != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeByteArray(this.data_normal);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.data_gasless);
        }
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
