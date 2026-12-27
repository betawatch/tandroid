// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class u8d extends TLMethod {
    public l2c app;
    public boolean compact;
    private int flags;
    public boolean fullscreen;
    public TLRPC.InputPeer peer;
    public String platform;
    public String start_param;
    public e1c theme_params;
    public boolean write_allowed;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_webViewResultUrl.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.requestAppWebView";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1398901710);
        int flag = TLObject.setFlag(this.flags, 1, this.write_allowed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 128, this.compact);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 256, this.fullscreen);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.start_param != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4, this.theme_params != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        this.peer.serializeToStream(outputSerializedData);
        this.app.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.start_param);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.theme_params.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.platform);
    }
}
