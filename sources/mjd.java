// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class mjd extends TLObject {
    public ArrayList<d2d> addresses;
    public ArrayList<qzc> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.userAddresses";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.addresses = Vector.deserialize(inputSerializedData, new dhd((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1836156075);
        Vector.serialize(outputSerializedData, this.addresses);
        Vector.serialize(outputSerializedData, this.users);
    }
}
