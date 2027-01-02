// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ipb extends jlb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "communityForbidden";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.access_hash = inputSerializedData.readInt64(z);
        }
        this.title = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-46343496);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            outputSerializedData.writeInt64(this.access_hash);
        }
        outputSerializedData.writeString(this.title);
    }
}
