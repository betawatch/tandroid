package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_chatlists_getLeaveChatlistSuggestions extends TLMethod<Vector<TLRPC.Peer>> {
    public TL_chatlists.TL_inputChatlistDialogFilter chatlist;

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.Peer> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new zb7((byte) 26));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-37955820);
        this.chatlist.serializeToStream(outputSerializedData);
    }
}
