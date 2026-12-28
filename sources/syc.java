// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class syc extends zsc {
    public String first_name;
    public String last_name;
    public long user_id;
    public ArrayList<g1d> usernames;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateUserName";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.first_name = inputSerializedData.readString(z);
        this.last_name = inputSerializedData.readString(z);
        this.usernames = Vector.deserialize(inputSerializedData, new wbe((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1484486364);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeString(this.first_name);
        outputSerializedData.writeString(this.last_name);
        Vector.serialize(outputSerializedData, this.usernames);
    }
}
