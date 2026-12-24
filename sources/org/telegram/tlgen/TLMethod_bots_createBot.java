package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_bots_createBot extends TLMethod<TLRPC.User> {
    private int flags;
    public TLRPC.InputUser manager_id;
    public String name;
    public String username;
    public boolean via_deeplink;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-441352405);
        int flag = TLObject.setFlag(this.flags, 1, this.via_deeplink);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.name);
        outputSerializedData.writeString(this.username);
        this.manager_id.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.User deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
    }
}
