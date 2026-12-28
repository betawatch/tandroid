// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class sqc extends qqc {
    public static final int constructor = 779004698;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "starsSubscription";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.canceled = TLObject.hasFlag(readInt32, 1);
        this.can_refulfill = TLObject.hasFlag(this.flags, 2);
        this.missing_balance = TLObject.hasFlag(this.flags, 4);
        this.bot_canceled = TLObject.hasFlag(this.flags, 128);
        this.id = inputSerializedData.readString(z);
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.until_date = inputSerializedData.readInt32(z);
        this.pricing = rqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.chat_invite_hash = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo = f2d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.invoice_slug = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.canceled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.can_refulfill);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.missing_balance);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.bot_canceled);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeString(this.id);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.until_date);
        this.pricing.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.chat_invite_hash);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeString(this.invoice_slug);
        }
    }
}
