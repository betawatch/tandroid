// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t1d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int id;
    public h1d title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "todoItem";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
        this.title = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-878074577);
        outputSerializedData.writeInt32(this.id);
        this.title.serializeToStream(outputSerializedData);
    }
}
