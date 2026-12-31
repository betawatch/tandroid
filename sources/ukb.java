// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ukb extends skb {
    public long hash;
    public ArrayList<mkb> bots = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "attachMenuBots";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.bots = Vector.deserialize(inputSerializedData, new nkb((byte) 1), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1011024320);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.bots);
        Vector.serialize(outputSerializedData, this.users);
    }
}
