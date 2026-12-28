// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class dce extends TLMethod {
    private int flags;
    public boolean force;
    public ArrayList<b9c> id = new ArrayList<>();
    public ArrayList<String> addresses = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        mjd mjdVar;
        if (-1836156075 != i) {
            mjdVar = null;
        } else {
            mjdVar = new mjd();
            mjdVar.addresses = new ArrayList<>();
            mjdVar.users = new ArrayList<>();
        }
        return (mjd) TLObject.TLdeserialize("wallet.userAddresses", mjdVar, inputSerializedData, i, z);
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
