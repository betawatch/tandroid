// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k5c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String id;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "paymentSavedCredentialsCard";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-842892769);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.title);
    }
}
