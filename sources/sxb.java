// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sxb extends TLObject {
    public static final /* synthetic */ int a = 0;
    public gqb birthday;
    public long contact_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contactBirthday";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.contact_id = inputSerializedData.readInt64(z);
        this.birthday = gqb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(496600883);
        outputSerializedData.writeInt64(this.contact_id);
        this.birthday.serializeToStream(outputSerializedData);
    }
}
