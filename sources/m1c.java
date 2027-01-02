// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class m1c extends c1c {
    public ArrayList<c1c> extended_media = new ArrayList<>();
    public String payload;
    public long stars_amount;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaPaidMedia";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.stars_amount = inputSerializedData.readInt64(z);
        this.extended_media = Vector.deserialize(inputSerializedData, new ffb((byte) 16), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.payload = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1005571194);
        int flag = TLObject.setFlag(this.flags, 1, this.payload != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.stars_amount);
        Vector.serialize(outputSerializedData, this.extended_media);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.payload);
        }
    }
}
