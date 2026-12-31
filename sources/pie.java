// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pie extends TLMethod {
    public ArrayList<jwc> attributes;
    private int flags;
    public ArrayList<Long> gift_ids;
    public int gift_num;
    public int limit;
    public boolean offerable;
    public String offset;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        zrd zrdVar;
        if (-16212822 != i) {
            zrdVar = null;
        } else {
            zrdVar = new zrd();
            zrdVar.gifts = new ArrayList<>();
            zrdVar.chats = new ArrayList<>();
            zrdVar.users = new ArrayList<>();
        }
        return (zrd) TLObject.TLdeserialize("payments.unlistedStarGifts", zrdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getUnlistedStarGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-73466747);
        int flag = TLObject.setFlag(this.flags, 1, this.offerable);
        this.flags = flag;
        ArrayList<jwc> arrayList = this.attributes;
        int flag2 = TLObject.setFlag(flag, 2, (arrayList == null || arrayList.isEmpty()) ? false : true);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.gift_num != 0);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        Vector.serializeLong(outputSerializedData, this.gift_ids);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.gift_num);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
