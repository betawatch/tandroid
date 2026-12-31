// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dzc extends uyc {
    @Override // uyc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-1073741825);
        this.flags = readInt32;
        this.refund = TLObject.hasFlag(readInt32, 8);
        this.pending = TLObject.hasFlag(this.flags, 16);
        this.failed = TLObject.hasFlag(this.flags, 64);
        this.gift = TLObject.hasFlag(this.flags, 1024);
        this.reaction = TLObject.hasFlag(this.flags, 2048);
        this.stargift_upgrade = TLObject.hasFlag(this.flags, 262144);
        this.business_transfer = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        this.stargift_resale = TLObject.hasFlag(this.flags, TLObject.FLAG_22);
        this.posts_search = TLObject.hasFlag(this.flags, 16777216);
        this.stargift_prepaid_upgrade = TLObject.hasFlag(this.flags, 33554432);
        this.stargift_drop_original_details = TLObject.hasFlag(this.flags, 67108864);
        this.phonegroup_message = TLObject.hasFlag(this.flags, TLObject.FLAG_27);
        this.stargift_auction_bid = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.offer = TLObject.hasFlag(this.flags, TLObject.FLAG_29);
        this.id = inputSerializedData.readString(z);
        this.amount = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.peer = lyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photo = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.transaction_date = inputSerializedData.readInt32(z);
            this.transaction_url = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.bot_payload = inputSerializedData.readByteArray(z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.extended_media = nbi.b(Vector.deserialize(inputSerializedData, new une((byte) 20), z));
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.subscription_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.giveaway_post_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.stargift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.floodskip_number = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.starref_commission_permille = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.starref_peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.starref_amount = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            this.paid_messages = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.premium_gift_months = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.ads_proceeds_from_date = inputSerializedData.readInt32(z);
            this.ads_proceeds_to_date = inputSerializedData.readInt32(z);
        }
        aci.a(this);
    }
}
