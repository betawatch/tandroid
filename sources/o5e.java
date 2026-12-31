// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o5e extends TLMethod {
    public boolean bots;
    public boolean broadcasts;
    private int flags;
    public int limit;
    public String q;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        fid fidVar;
        if (-1290580579 != i) {
            fidVar = null;
        } else {
            fidVar = new fid();
            fidVar.my_results = new ArrayList<>();
            fidVar.results = new ArrayList<>();
            fidVar.chats = new ArrayList<>();
            fidVar.users = new ArrayList<>();
        }
        return (fid) TLObject.TLdeserialize("contacts.found", fidVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.search";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(99978511);
        int flag = TLObject.setFlag(this.flags, 1, this.broadcasts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.bots);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.q);
        outputSerializedData.writeInt32(this.limit);
    }
}
