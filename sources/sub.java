// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sub extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String description;
    public rub filter;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "dialogFilterSuggested";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter = rub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.description = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2004110666);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.description);
    }
}
