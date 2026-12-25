package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_messages_getInlineBotResults extends TLMethod<TLRPC.messages_BotResults> {
    public TLRPC.InputUser bot;
    private int flags;
    public TLRPC.InputGeoPoint geo_point;
    public String offset;
    public TLRPC.InputPeer peer;
    public String query;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1364105629);
        int flag = TLObject.setFlag(this.flags, 1, this.geo_point != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.bot.serializeToStream(outputSerializedData);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.geo_point.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.query);
        outputSerializedData.writeString(this.offset);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.messages_BotResults deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_BotResults.TLdeserialize(inputSerializedData, i, z);
    }
}
