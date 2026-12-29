// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r5d extends TLObject {
    private int flags;
    public String privacy_policy_url;
    public ArrayList<tpc> required_types = new ArrayList<>();
    public ArrayList<xpc> values = new ArrayList<>();
    public ArrayList<ypc> errors = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.authorizationForm";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.required_types = Vector.deserialize(inputSerializedData, new xrb((byte) 23), z);
        this.values = Vector.deserialize(inputSerializedData, new wxc((byte) 8), z);
        this.errors = Vector.deserialize(inputSerializedData, new wxc((byte) 9), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.privacy_policy_url = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1389486888);
        outputSerializedData.writeInt32(this.flags);
        Vector.serialize(outputSerializedData, this.required_types);
        Vector.serialize(outputSerializedData, this.values);
        Vector.serialize(outputSerializedData, this.errors);
        Vector.serialize(outputSerializedData, this.users);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.privacy_policy_url);
        }
    }
}
