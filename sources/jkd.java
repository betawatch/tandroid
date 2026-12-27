// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jkd extends TLMethod {
    private int flags;
    public boolean force;
    public ArrayList<TLRPC.InputUser> id = new ArrayList<>();
    public ArrayList<String> addresses = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        drc drcVar;
        if (-1836156075 != i) {
            drcVar = null;
        } else {
            drcVar = new drc();
            drcVar.addresses = new ArrayList<>();
            drcVar.users = new ArrayList<>();
        }
        return (drc) TLObject.TLdeserialize("wallet.userAddresses", drcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.getUserAddresses";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1383456733);
        int flag = TLObject.setFlag(this.flags, 1, this.force);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.id);
        Vector.serializeString(outputSerializedData, this.addresses);
    }
}
