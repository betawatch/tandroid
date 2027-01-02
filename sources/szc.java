// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class szc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long document_id;
    public ArrayList<String> keyword;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stickerKeyword";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document_id = inputSerializedData.readInt64(z);
        this.keyword = Vector.deserializeString(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-50416996);
        outputSerializedData.writeInt64(this.document_id);
        Vector.serializeString(outputSerializedData, this.keyword);
    }
}
