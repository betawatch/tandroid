// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class kyc extends iyc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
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
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.until_date = inputSerializedData.readInt32(z);
        this.pricing = jyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.chat_invite_hash = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.photo = scd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.invoice_slug = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(779004698);
        int flag = TLObject.setFlag(this.flags, 1, this.canceled);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.can_refulfill);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.missing_balance);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.bot_canceled);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.chat_invite_hash != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 16, this.title != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 32, this.photo != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 64, this.invoice_slug != null);
        this.flags = flag8;
        outputSerializedData.writeInt32(flag8);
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
