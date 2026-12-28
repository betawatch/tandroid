// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ayb extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String description;
    public zxb filter;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "dialogFilterSuggested";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.filter = zxb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.description = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2004110666);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.description);
    }
}
