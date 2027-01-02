// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mvb extends TLObject {
    public String country;
    private int flags;
    public long hash;
    public boolean need_check;
    public h1d text;

    public static mvb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (mvb) TLObject.TLdeserialize("factCheck", -1197736753 != i ? null : new mvb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "factCheck";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.need_check = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.country = inputSerializedData.readString(z);
            this.text = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.hash = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1197736753);
        int flag = TLObject.setFlag(this.flags, 1, this.need_check);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.country);
            this.text.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.hash);
    }
}
