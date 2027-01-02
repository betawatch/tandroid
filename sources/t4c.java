// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t4c extends TLObject {
    public boolean ambiguous;
    public String carrier;
    public int flags;
    public String ios_token;
    public int subscription_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputSimInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.ambiguous = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.subscription_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.carrier = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.ios_token = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1435250689);
        int flag = TLObject.setFlag(this.flags, 2, this.ambiguous);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.carrier != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.ios_token != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.subscription_id);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.carrier);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.ios_token);
        }
    }
}
