package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_messages_acceptUrlAuth extends TLMethod<TLRPC.UrlAuthResult> {
    public int button_id;
    public int flags;
    public String match_code;
    public int msg_id;
    public TLRPC.InputPeer peer;
    public boolean share_phone_number;
    public TL_wallet.inputTonConnectOauthSession tonconnect_session;
    public String url;
    public boolean write_allowed;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(417156754);
        int flag = TLObject.setFlag(this.flags, 1, this.write_allowed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.share_phone_number);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.url != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.match_code != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.tonconnect_session != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
            outputSerializedData.writeInt32(this.button_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.match_code);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.tonconnect_session.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.UrlAuthResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.UrlAuthResult.TLdeserialize(inputSerializedData, i, z);
    }
}
