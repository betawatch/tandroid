// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b8e extends TLMethod {
    public int flags;
    public int icon_color;
    public long icon_emoji_id;
    public r2c peer;
    public long random_id;
    public r2c send_as;
    public String title;
    public boolean title_missing;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return k8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.createForumTopic";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(798540757);
        int flag = TLObject.setFlag(this.flags, 16, this.title_missing);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.send_as != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.icon_color);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.icon_emoji_id);
        }
        outputSerializedData.writeInt64(this.random_id);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
    }
}
