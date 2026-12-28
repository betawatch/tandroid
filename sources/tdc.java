// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class tdc extends ibc {
    public static final int constructor = 827428507;
    public int button_id;
    public ArrayList<cic> peers = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageActionRequestedPeer";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.button_id = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new j57((byte) 26), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt32(this.button_id);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
