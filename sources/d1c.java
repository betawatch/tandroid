// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d1c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public TL_account.TL_birthday birthday;
    public long contact_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contactBirthday";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.contact_id = inputSerializedData.readInt64(z);
        this.birthday = TL_account.TL_birthday.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(496600883);
        outputSerializedData.writeInt64(this.contact_id);
        this.birthday.serializeToStream(outputSerializedData);
    }
}
