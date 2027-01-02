// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mrb extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String description;
    public lrb filter;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "dialogFilterSuggested";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter = lrb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.description = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2004110666);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.description);
    }
}
