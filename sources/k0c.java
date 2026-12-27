// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k0c extends TLObject {
    private int flags;
    public boolean offline_only;
    public TL_account.TL_businessRecipients recipients;
    public l0c schedule;
    public int shortcut_id;

    public static k0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (k0c) TLObject.TLdeserialize("businessAwayMessage", -283809188 != i ? null : new k0c(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "businessAwayMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.offline_only = TLObject.hasFlag(readInt32, 1);
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.schedule = l0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.recipients = TL_account.TL_businessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-283809188);
        int flag = TLObject.setFlag(this.flags, 1, this.offline_only);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.schedule.serializeToStream(outputSerializedData);
        this.recipients.serializeToStream(outputSerializedData);
    }
}
