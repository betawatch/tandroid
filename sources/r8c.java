// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r8c extends m8c {
    public long query_id;
    public String result_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaAreaVenue";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = n8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.query_id = inputSerializedData.readInt64(z);
        this.result_id = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1300094593);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.query_id);
        outputSerializedData.writeString(this.result_id);
    }
}
