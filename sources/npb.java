// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class npb extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long bot_id;
    public int date;
    public String device;
    public int flags;
    public String location;
    public aib recipients;
    public bib rights;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "connectedBot";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.bot_id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z);
        this.recipients = (aib) TLObject.TLdeserialize("businessBotRecipients", -1198722189 != readInt32 ? null : new aib(), inputSerializedData, readInt32, z);
        int readInt322 = inputSerializedData.readInt32(z);
        this.rights = (bib) TLObject.TLdeserialize("businessBotRights", -1604170505 == readInt322 ? new bib() : null, inputSerializedData, readInt322, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.device = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.location = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(54448129);
        int flag = TLObject.setFlag(this.flags, 1, this.device != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.location != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.bot_id);
        this.recipients.serializeToStream(outputSerializedData);
        this.rights.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.device);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.date);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.location);
        }
    }
}
