// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b6e extends TLMethod {
    private int flags;
    public int limit;
    public String query;
    public boolean refresh;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        wid widVar;
        if (-1096716611 != i) {
            widVar = null;
        } else {
            widVar = new wid();
            widVar.items = new ArrayList<>();
            widVar.chats = new ArrayList<>();
            widVar.users = new ArrayList<>();
        }
        return (wid) TLObject.TLdeserialize("feed.forYouFeed", widVar, inputSerializedData, i, z);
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
