// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class onb extends jnb {
    @Override // jnb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-8193);
        this.flags = readInt32;
        this.channel = TLObject.hasFlag(readInt32, 1);
        this.broadcast = TLObject.hasFlag(this.flags, 2);
        this.isPublic = TLObject.hasFlag(this.flags, 4);
        this.megagroup = TLObject.hasFlag(this.flags, 8);
        this.request_needed = TLObject.hasFlag(this.flags, 64);
        this.verified = TLObject.hasFlag(this.flags, 128);
        this.scam = TLObject.hasFlag(this.flags, 256);
        this.fake = TLObject.hasFlag(this.flags, 512);
        this.can_refulfill_subscription = TLObject.hasFlag(this.flags, 2048);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.about = inputSerializedData.readString(z);
        }
        this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.participants_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.participants = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
        }
        this.color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.subscription_pricing = jyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.subscription_form_id = inputSerializedData.readInt64(z);
        }
    }
}
