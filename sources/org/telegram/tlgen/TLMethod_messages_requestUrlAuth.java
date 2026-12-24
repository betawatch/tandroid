package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_messages_requestUrlAuth extends TLMethod<TLRPC.UrlAuthResult> {
    public int button_id;
    public int flags;
    public String in_app_origin;
    public int msg_id;
    public TLRPC.InputPeer peer;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1991456356);
        int flag = TLObject.setFlag(this.flags, 4, this.url != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.in_app_origin != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.peer.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.msg_id);
            outputSerializedData.writeInt32(this.button_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.url);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.in_app_origin);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.UrlAuthResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.UrlAuthResult.TLdeserialize(inputSerializedData, i, z);
    }
}
