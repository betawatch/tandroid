// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o8c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public TLRPC.Document document;
    public ArrayList<String> languages = new ArrayList<>();
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "transcriptionModel";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages = Vector.deserializeString(inputSerializedData, z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(12676885);
        this.document.serializeToStream(outputSerializedData);
        Vector.serializeString(outputSerializedData, this.languages);
        outputSerializedData.writeInt32(this.version);
    }
}
