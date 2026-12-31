// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jsd extends TLObject {
    public TLRPC.Photo photo;
    public ArrayList<s8d> users;

    public static jsd a(InputSerializedData inputSerializedData, int i, boolean z) {
        jsd jsdVar;
        if (539045032 != i) {
            jsdVar = null;
        } else {
            jsdVar = new jsd();
            jsdVar.users = new ArrayList<>();
        }
        return (jsd) TLObject.TLdeserialize("photos.photo", jsdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "photos.photo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(539045032);
        this.photo.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
