// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class sec extends fec {
    public ArrayList<Long> channels = new ArrayList<>();
    public ArrayList<String> countries_iso2 = new ArrayList<>();
    public int months;
    public boolean only_new_subscribers;
    public String prize_description;
    public int quantity;
    public long stars;
    public int until_date;
    public boolean winners_are_visible;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageMediaGiveaway";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.only_new_subscribers = TLObject.hasFlag(readInt32, 1);
        this.winners_are_visible = TLObject.hasFlag(this.flags, 4);
        this.channels = Vector.deserializeLong(inputSerializedData, z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.countries_iso2 = Vector.deserializeString(inputSerializedData, z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.prize_description = inputSerializedData.readString(z);
        }
        this.quantity = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.months = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.stars = inputSerializedData.readInt64(z);
        }
        this.until_date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1442366485);
        int flag = TLObject.setFlag(this.flags, 1, this.only_new_subscribers);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.winners_are_visible);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.prize_description != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        Vector.serializeLong(outputSerializedData, this.channels);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeString(outputSerializedData, this.countries_iso2);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.prize_description);
        }
        outputSerializedData.writeInt32(this.quantity);
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.months);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt64(this.stars);
        }
        outputSerializedData.writeInt32(this.until_date);
    }
}
