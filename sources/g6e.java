// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g6e extends TLMethod {
    private int flags;
    public int limit;
    public String query;
    public boolean refresh;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ajd ajdVar;
        if (-1096716611 != i) {
            ajdVar = null;
        } else {
            ajdVar = new ajd();
            ajdVar.items = new ArrayList<>();
            ajdVar.chats = new ArrayList<>();
            ajdVar.users = new ArrayList<>();
        }
        return (ajd) TLObject.TLdeserialize("feed.forYouFeed", ajdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.getForYou";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(867755499);
        int flag = TLObject.setFlag(this.flags, 2, this.refresh);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.query != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.query);
        }
        outputSerializedData.writeInt32(this.limit);
    }
}
