// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fkc extends oic {
    public ArrayList<clc> articles;
    public qrc title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockRelatedArticles";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.articles = Vector.deserialize(inputSerializedData, new tbc((byte) 9), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(370236054);
        this.title.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.articles);
    }
}
