// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tdd extends TLObject {
    private int flags;
    public String privacy_policy_url;
    public ArrayList<cuc> required_types = new ArrayList<>();
    public ArrayList<guc> values = new ArrayList<>();
    public ArrayList<huc> errors = new ArrayList<>();
    public ArrayList<s8d> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.authorizationForm";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.required_types = Vector.deserialize(inputSerializedData, new zgc((byte) 10), z);
        this.values = Vector.deserialize(inputSerializedData, new ddd((byte) 1), z);
        this.errors = Vector.deserialize(inputSerializedData, new ddd((byte) 2), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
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
