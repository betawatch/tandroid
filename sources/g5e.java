// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g5e extends TLMethod {
    private int flags;
    public boolean revoke;
    public boolean temporary;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return (kvb) TLObject.TLdeserialize("exportedNoPaidMessagesToken", 1767755842 != i ? null : new kvb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.exportNoPaidMessagesToken";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2084206930);
        int flag = TLObject.setFlag(this.flags, 1, this.revoke);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.temporary);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }
}
