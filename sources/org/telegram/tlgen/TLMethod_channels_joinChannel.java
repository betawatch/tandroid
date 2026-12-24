package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_channels_joinChannel extends TLMethod<TLRPC.ChatInviteJoinResult> {
    public TLRPC.InputChannel channel;
    private int flags;
    public boolean for_news;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1097643276);
        int flag = TLObject.setFlag(this.flags, 1, this.for_news);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.ChatInviteJoinResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.ChatInviteJoinResult.TLdeserialize(inputSerializedData, i, z);
    }
}
