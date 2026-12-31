// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class sxb extends rxb {
    public static final int constructor = 1767755842;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "exportedNoPaidMessagesToken";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.token = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.expires = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.token);
        outputSerializedData.writeString(this.url);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.expires);
        }
    }
}
