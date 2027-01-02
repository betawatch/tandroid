// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d4e extends TLMethod {
    public long background_emoji_id;
    public hyb channel;
    public int color;
    public int flags;
    public boolean for_profile;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return k8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "channels.updateColor";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-659933583);
        int flag = TLObject.setFlag(this.flags, 2, this.for_profile);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.color);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.background_emoji_id);
        }
    }
}
