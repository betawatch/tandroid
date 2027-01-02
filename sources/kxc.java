// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class kxc extends cwc {
    public int fee_bps;
    public boolean my_sale;
    public long offer_min_amount;
    public int offer_min_stars;
    public boolean onchain_sale;
    public String owner_name;
    public amc peer_color;
    public boolean theme_available;
    public long value_week_ago_usd_amount;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftUnique";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.require_premium = TLObject.hasFlag(readInt32, 64);
        this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
        this.theme_available = TLObject.hasFlag(this.flags, 512);
        this.burned = TLObject.hasFlag(this.flags, TLObject.FLAG_14);
        this.crafted = TLObject.hasFlag(this.flags, 32768);
        this.onchain_sale = TLObject.hasFlag(this.flags, 131072);
        this.fixed_sale = TLObject.hasFlag(this.flags, TLObject.FLAG_19);
        this.my_sale = TLObject.hasFlag(this.flags, TLObject.FLAG_21);
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.offer_min_amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            this.fee_bps = inputSerializedData.readInt32(z);
        }
        this.id = inputSerializedData.readInt64(z);
        this.gift_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.slug = inputSerializedData.readString(z);
        this.num = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.owner_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.owner_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.owner_address = inputSerializedData.readString(z);
        }
        this.attributes = Vector.deserialize(inputSerializedData, new tbc((byte) 23), z);
        this.availability_issued = inputSerializedData.readInt32(z);
        this.availability_total = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gift_address = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.resell_amount = Vector.deserialize(inputSerializedData, new tbc((byte) 24), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.released_by = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.value_amount = inputSerializedData.readInt64(z);
            this.value_currency = inputSerializedData.readString(z);
            this.value_usd_amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.theme_peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.peer_color = amc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.host_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            this.offer_min_stars = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.craft_chance_permille = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.value_week_ago_usd_amount = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-957108301);
        int flag = TLObject.setFlag(this.flags, 64, this.require_premium);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 128, this.resale_ton_only);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 512, this.theme_available);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, TLObject.FLAG_14, this.burned);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32768, this.crafted);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 131072, this.onchain_sale);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_19, this.fixed_sale);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_21, this.my_sale);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 1, this.owner_id != null);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 2, this.owner_name != null);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 4, this.owner_address != null);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 8, this.gift_address != null);
        this.flags = flag12;
        ArrayList<ayc> arrayList = this.resell_amount;
        int flag13 = TLObject.setFlag(flag12, 16, (arrayList == null || arrayList.isEmpty()) ? false : true);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 32, this.released_by != null);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 1024, this.theme_peer != null);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, 2048, this.peer_color != null);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, TLObject.FLAG_12, this.host_id != null);
        this.flags = flag17;
        outputSerializedData.writeInt32(flag17);
        if (TLObject.hasFlag(this.flags, 262144)) {
            outputSerializedData.writeInt64(this.offer_min_amount);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_20)) {
            outputSerializedData.writeInt32(this.fee_bps);
        }
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.gift_id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeInt32(this.num);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.owner_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.owner_name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.owner_address);
        }
        Vector.serialize(outputSerializedData, this.attributes);
        outputSerializedData.writeInt32(this.availability_issued);
        outputSerializedData.writeInt32(this.availability_total);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.gift_address);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.resell_amount);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.released_by.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt64(this.value_amount);
            outputSerializedData.writeString(this.value_currency);
            outputSerializedData.writeInt64(this.value_usd_amount);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.theme_peer.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.peer_color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_12)) {
            this.host_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_13)) {
            outputSerializedData.writeInt32(this.offer_min_stars);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeInt32(this.craft_chance_permille);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            outputSerializedData.writeInt64(this.value_week_ago_usd_amount);
        }
    }
}
