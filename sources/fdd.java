// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fdd extends ycd {
    public ArrayList<dsb> documents = new ArrayList<>();
    public j1d settings;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "webPageAttributeTheme";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.documents = Vector.deserialize(inputSerializedData, new fce((byte) 19), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.settings = j1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1421174295);
        int flag = TLObject.setFlag(this.flags, 2, this.settings != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.documents);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.settings.serializeToStream(outputSerializedData);
        }
    }
}
