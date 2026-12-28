// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j7d extends TLObject {
    public ArrayList<tub> chats;
    public ArrayList<cic> my_results;
    public ArrayList<cic> results;
    public ArrayList<qzc> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.found";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.my_results = Vector.deserialize(inputSerializedData, new j57((byte) 26), z);
        this.results = Vector.deserialize(inputSerializedData, new j57((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1290580579);
        Vector.serialize(outputSerializedData, this.my_results);
        Vector.serialize(outputSerializedData, this.results);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
