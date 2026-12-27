// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class coc extends TLObject {
    public TL_phone.PhoneCall phone_call;
    public ArrayList<TLRPC.User> users;

    public static coc a(InputSerializedData inputSerializedData, int i, boolean z) {
        coc cocVar;
        if (-326966976 != i) {
            cocVar = null;
        } else {
            cocVar = new coc();
            cocVar.users = new ArrayList<>();
        }
        return (coc) TLObject.TLdeserialize("phone.phoneCall", cocVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.phoneCall";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_call = TL_phone.PhoneCall.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new qid((byte) 5), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-326966976);
        this.phone_call.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
