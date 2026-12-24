package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class TLMethod_messages_requestMainWebView extends TLMethod<TLRPC.TL_webViewResultUrl> {
    public TLRPC.InputUser bot;
    public boolean compact;
    private int flags;
    public boolean fullscreen;
    public TLRPC.InputPeer peer;
    public String platform;
    public String start_param;
    public TLRPC.TL_dataJSON theme_params;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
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

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_webViewResultUrl deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_webViewResultUrl.TLdeserialize(inputSerializedData, i, z);
    }
}
