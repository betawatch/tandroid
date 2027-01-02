// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class tcd extends scd {
    public long access_hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "webDocument";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.access_hash = inputSerializedData.readInt64(z);
        this.size = inputSerializedData.readInt32(z);
        this.mime_type = inputSerializedData.readString(z);
        this.attributes = Vector.deserialize(inputSerializedData, new fce((byte) 18), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(475467473);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.access_hash);
        outputSerializedData.writeInt32(this.size);
        outputSerializedData.writeString(this.mime_type);
        Vector.serialize(outputSerializedData, this.attributes);
    }
}
