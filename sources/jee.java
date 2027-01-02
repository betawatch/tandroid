// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class jee extends TLMethod {
    public g6c bot;
    public boolean compact;
    private int flags;
    public boolean fullscreen;
    public r2c peer;
    public String platform;
    public String start_param;
    public vpb theme_params;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return rdd.a(inputSerializedData, i, z);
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
