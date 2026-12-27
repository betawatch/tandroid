// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class doc extends TLObject {
    public TLRPC.Photo photo;
    public ArrayList<TLRPC.User> users;

    public static doc a(InputSerializedData inputSerializedData, int i, boolean z) {
        doc docVar;
        if (539045032 != i) {
            docVar = null;
        } else {
            docVar = new doc();
            docVar.users = new ArrayList<>();
        }
        return (doc) TLObject.TLdeserialize("photos.photo", docVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "photos.photo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new qid((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(539045032);
        this.photo.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
