// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class had extends TLMethod {
    public TLRPC.InputUser bot;
    public boolean compact;
    private int flags;
    public boolean fullscreen;
    public TLRPC.InputPeer peer;
    public String platform;
    public String start_param;
    public l2c theme_params;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_webViewResultUrl.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.requestMainWebView";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-908059013);
        int flag = TLObject.setFlag(this.flags, 128, this.compact);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 256, this.fullscreen);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.start_param != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 1, this.theme_params != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        this.bot.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.start_param);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.platform);
    }
}
