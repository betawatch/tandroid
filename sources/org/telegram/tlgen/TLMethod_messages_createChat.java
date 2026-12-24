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
public class TLMethod_messages_createChat extends TLMethod<TLRPC.TL_messages_invitedUsers> {
    public int flags;
    public String title;
    public int ttl_period;
    public ArrayList<TLRPC.InputUser> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1831936556);
        outputSerializedData.writeInt32(this.flags);
        Vector.serialize(outputSerializedData, this.users);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_invitedUsers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_invitedUsers.TLdeserialize(inputSerializedData, i, z);
    }
}
