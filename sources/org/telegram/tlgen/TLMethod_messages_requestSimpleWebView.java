package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public class TLMethod_messages_requestSimpleWebView extends TLMethod<TLRPC.TL_webViewResultUrl> {
    public TLRPC.InputUser bot;
    public boolean compact;
    private int flags;
    public boolean from_side_menu;
    public boolean from_switch_webview;
    public boolean fullscreen;
    public String platform;
    public String start_param;
    public TLRPC.TL_dataJSON theme_params;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1094336115);
        int flag = TLObject.setFlag(this.flags, 2, this.from_switch_webview);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.from_side_menu);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.compact);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 256, this.fullscreen);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.url != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 16, this.start_param != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 1, this.theme_params != null);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        this.bot.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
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
