// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h6e extends TLMethod {
    private int flags;
    public int limit;
    public String offset;
    public String query;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        cjd cjdVar;
        if (173820154 != i) {
            cjdVar = null;
        } else {
            cjdVar = new cjd();
            cjdVar.items = new ArrayList<>();
            cjdVar.chats = new ArrayList<>();
            cjdVar.users = new ArrayList<>();
        }
        return (cjd) TLObject.TLdeserialize("feed.hiddenChannels", cjdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.getHiddenChannels";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-310642645);
        int flag = TLObject.setFlag(this.flags, 1, this.query != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.query);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
