// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j8c extends g8c {
    public String few_value;
    private int flags;
    public String many_value;
    public String one_value;
    public String other_value;
    public String two_value;
    public String zero_value;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "langPackStringPluralized";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.key = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.zero_value = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.one_value = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.two_value = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.few_value = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.many_value = inputSerializedData.readString(z);
        }
        this.other_value = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1816636575);
        int flag = TLObject.setFlag(this.flags, 1, this.zero_value != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.one_value != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.two_value != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.few_value != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.many_value != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeString(this.key);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.zero_value);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.one_value);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.two_value);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.few_value);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.many_value);
        }
        outputSerializedData.writeString(this.other_value);
    }
}
