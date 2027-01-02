// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class lqd extends jqd {
    public static final int constructor = -512366993;
    public int activated_count;
    public int finish_date;
    public int flags;
    public String gift_code_slug;
    public boolean refunded;
    public long stars_prize;
    public int start_date;
    public boolean winner;
    public int winners_count;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "payments.giveawayInfoResults";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.winner = TLObject.hasFlag(readInt32, 1);
        this.refunded = TLObject.hasFlag(this.flags, 2);
        this.start_date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.gift_code_slug = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.stars_prize = inputSerializedData.readInt64(z);
        }
        this.finish_date = inputSerializedData.readInt32(z);
        this.winners_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.activated_count = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.winner);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.refunded);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.gift_code_slug != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt32(this.start_date);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.gift_code_slug);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt64(this.stars_prize);
        }
        outputSerializedData.writeInt32(this.finish_date);
        outputSerializedData.writeInt32(this.winners_count);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.activated_count);
        }
    }
}
