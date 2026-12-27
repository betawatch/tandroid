// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class k3d extends TLMethod {
    public int button_id;
    public int flags;
    public String match_code;
    public int msg_id;
    public TLRPC.InputPeer peer;
    public boolean share_phone_number;
    public k5c tonconnect_session;
    public String url;
    public boolean write_allowed;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.UrlAuthResult.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.acceptUrlAuth";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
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
}
