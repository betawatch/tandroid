// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a8d extends z7d {
    public long hash;
    public ArrayList<srb> tones = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "aicompose.tones";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.tones = Vector.deserialize(inputSerializedData, new wxc((byte) 23), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1822232318);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.tones);
        Vector.serialize(outputSerializedData, this.users);
    }
}
