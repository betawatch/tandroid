// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ome extends TLMethod {
    private int flags;
    public boolean hidden;
    public boolean next;
    public String state;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (htd) TLObject.TLdeserialize("stories.AllStories", i != 291044926 ? i != 1862033025 ? null : new itd() : new jtd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.getAllStories";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-290400731);
        int flag = TLObject.setFlag(this.flags, 2, this.next);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.hidden);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.state != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.state);
        }
    }
}
