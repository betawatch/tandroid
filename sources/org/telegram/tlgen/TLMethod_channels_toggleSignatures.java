package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_channels_toggleSignatures extends TLMethod<TLRPC.Updates> {
    public TLRPC.InputChannel channel;
    private int flags;
    public boolean profiles_enabled;
    public boolean signatures_enabled;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1099781276);
        int flag = TLObject.setFlag(this.flags, 1, this.signatures_enabled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.profiles_enabled);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.channel.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
