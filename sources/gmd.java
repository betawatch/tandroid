// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gmd extends fmd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.dhConfig";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.g = inputSerializedData.readInt32(z);
        this.p = inputSerializedData.readByteArray(z);
        this.version = inputSerializedData.readInt32(z);
        this.random = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(740433629);
        outputSerializedData.writeInt32(this.g);
        outputSerializedData.writeByteArray(this.p);
        outputSerializedData.writeInt32(this.version);
        outputSerializedData.writeByteArray(this.random);
    }
}
