package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_messages_setChatAvailableReactions extends TLMethod<TLRPC.Updates> {
    public TLRPC.ChatReactions available_reactions;
    public int flags;
    public boolean paid_enabled;
    public TLRPC.InputPeer peer;
    public int reactions_limit;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2041895551);
        outputSerializedData.writeInt32(this.flags);
        this.peer.serializeToStream(outputSerializedData);
        this.available_reactions.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.reactions_limit);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeBool(this.paid_enabled);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
