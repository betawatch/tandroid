package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_fragment_assignUsername extends TLMethod<TL_fragment.AssignUsernameResult> {
    private int flags;
    public TLRPC.InputPeer peer;
    public String username;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1657372132);
        int flag = TLObject.setFlag(this.flags, 1, this.peer != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.username);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_fragment.AssignUsernameResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_fragment.AssignUsernameResult.TLdeserialize(inputSerializedData, i, z);
    }
}
