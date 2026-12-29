// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class lgc extends aec {
    public static final int constructor = 827428507;
    public int button_id;
    public ArrayList<ukc> peers = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageActionRequestedPeer";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.button_id = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new r67((byte) 26), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt32(this.button_id);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
