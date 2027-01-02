// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jsd extends TLObject {
    public ArrayList<jlb> chats;
    public ArrayList<mwb> top_donors;
    public long total_stars;
    public ArrayList<w8d> users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.groupCallStars";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.total_stars = inputSerializedData.readInt64(z);
        this.top_donors = Vector.deserialize(inputSerializedData, new isd((byte) 0), z);
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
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
