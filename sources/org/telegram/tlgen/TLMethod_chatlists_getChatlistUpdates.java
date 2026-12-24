package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_chatlists;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_chatlists_getChatlistUpdates extends TLMethod<TL_chatlists.TL_chatlists_chatlistUpdates> {
    public TL_chatlists.TL_inputChatlistDialogFilter chatlist;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1992190687);
        this.chatlist.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_chatlists.TL_chatlists_chatlistUpdates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_chatlists.TL_chatlists_chatlistUpdates.TLdeserialize(inputSerializedData, i, z);
    }
}
