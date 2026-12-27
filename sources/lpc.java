// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lpc extends TLObject {
    public TLRPC.Photo photo;
    public ArrayList<TLRPC.User> users;

    public static lpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        lpc lpcVar;
        if (539045032 != i) {
            lpcVar = null;
        } else {
            lpcVar = new lpc();
            lpcVar.users = new ArrayList<>();
        }
        return (lpc) TLObject.TLdeserialize("photos.photo", lpcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "photos.photo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(539045032);
        this.photo.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
