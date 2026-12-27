// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class kad extends TLMethod {
    public TLRPC.InputUser bot;
    public boolean compact;
    private int flags;
    public boolean from_bot_menu;
    public boolean fullscreen;
    public TLRPC.InputPeer peer;
    public String platform;
    public TLRPC.InputReplyTo reply_to;
    public TLRPC.InputPeer send_as;
    public boolean silent;
    public String start_param;
    public l2c theme_params;
    public String url;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_webViewResultUrl.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.requestWebView";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(647873217);
        int flag = TLObject.setFlag(this.flags, 16, this.from_bot_menu);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.silent);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.compact);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 256, this.fullscreen);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 2, this.url != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 8, this.start_param != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 4, this.theme_params != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 1, this.reply_to != null);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, TLObject.FLAG_13, this.send_as != null);
        this.flags = flag9;
        outputSerializedData.writeInt32(flag9);
        this.peer.serializeToStream(outputSerializedData);
        this.bot.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.start_param);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.platform);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
    }
}
