package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class TLMethod_messages_prolongWebView extends TLMethod<TLRPC.Bool> {
    public TLRPC.InputUser bot;
    private int flags;
    public TLRPC.InputPeer peer;
    public long query_id;
    public TLRPC.InputReplyTo reply_to;
    public TLRPC.InputPeer send_as;
    public boolean silent;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1328014717);
        int flag = TLObject.setFlag(this.flags, 32, this.silent);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.reply_to != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, TLObject.FLAG_13, this.send_as != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.query_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
