// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hyc extends TLObject {
    private int flags;
    public int next_withdrawal_at;
    public boolean withdrawal_enabled;
    public ayc current_balance = new byc();
    public ayc available_balance = new byc();
    public ayc overall_revenue = new byc();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starsRevenueStatus";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.withdrawal_enabled = TLObject.hasFlag(readInt32, 1);
        this.current_balance = ayc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.available_balance = ayc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.overall_revenue = ayc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_withdrawal_at = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-21080943);
        int flag = TLObject.setFlag(this.flags, 1, this.withdrawal_enabled);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.current_balance.serializeToStream(outputSerializedData);
        this.available_balance.serializeToStream(outputSerializedData);
        this.overall_revenue.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.next_withdrawal_at);
        }
    }
}
