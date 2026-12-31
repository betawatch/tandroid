// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dsd extends TLObject {
    public ArrayList<iqb> chats;
    public ArrayList<uyb> top_donors;
    public long total_stars;
    public ArrayList<s8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.groupCallStars";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.total_stars = inputSerializedData.readInt64(z);
        this.top_donors = Vector.deserialize(inputSerializedData, new ppd((byte) 19), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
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
