// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class tic extends oic {
    public qrc author;
    public int published_date;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockAuthorDate";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.author = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.published_date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1162877472);
        this.author.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.published_date);
    }
}
