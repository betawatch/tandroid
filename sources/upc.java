// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class upc extends tpc {
    private int flags;
    public boolean native_names;
    public boolean selfie_required;
    public boolean translation_required;
    public jqc type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureRequiredType";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.native_names = TLObject.hasFlag(readInt32, 1);
        this.selfie_required = TLObject.hasFlag(this.flags, 2);
        this.translation_required = TLObject.hasFlag(this.flags, 4);
        this.type = jqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2103600678);
        int flag = TLObject.setFlag(this.flags, 1, this.native_names);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.selfie_required);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.translation_required);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.type.serializeToStream(outputSerializedData);
    }
}
