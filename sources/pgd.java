// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pgd extends TLObject {
    public ArrayList<tub> chats;
    public ArrayList<TL_phone.groupCallDonor> top_donors;
    public long total_stars;
    public ArrayList<qzc> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.groupCallStars";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.total_stars = inputSerializedData.readInt64(z);
        this.top_donors = Vector.deserialize(inputSerializedData, new ncd((byte) 22), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1658995418);
        outputSerializedData.writeInt64(this.total_stars);
        Vector.serialize(outputSerializedData, this.top_donors);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
