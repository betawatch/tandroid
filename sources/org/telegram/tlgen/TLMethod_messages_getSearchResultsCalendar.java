package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getSearchResultsCalendar extends TLMethod<TLRPC.TL_messages_searchResultsCalendar> {
    public TLRPC.MessagesFilter filter;
    private int flags;
    public int offset_date;
    public int offset_id;
    public TLRPC.InputPeer peer;
    public TLRPC.InputPeer saved_peer_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1789130429);
        int flag = TLObject.setFlag(this.flags, 4, this.saved_peer_id != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset_id);
        outputSerializedData.writeInt32(this.offset_date);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_searchResultsCalendar deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_searchResultsCalendar.TLdeserialize(inputSerializedData, i, z);
    }
}
