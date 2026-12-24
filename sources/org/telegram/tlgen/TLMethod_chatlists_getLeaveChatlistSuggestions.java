package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_chatlists_getLeaveChatlistSuggestions extends TLMethod<Vector<TLRPC.Peer>> {
    public TL_chatlists.TL_inputChatlistDialogFilter chatlist;

    @Override // org.telegram.tgnet.TLMethod
    public Vector<TLRPC.Peer> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new o67((byte) 22));
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-37955820);
        this.chatlist.serializeToStream(outputSerializedData);
    }
}
