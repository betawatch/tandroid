// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cyc extends TLObject {
    public static final /* synthetic */ int a = 0;
    private int flags;
    public boolean isDefault;
    public long per_user_stars;
    public int users;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starsGiveawayWinnersOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.isDefault = TLObject.hasFlag(readInt32, 1);
        this.users = inputSerializedData.readInt32(z);
        this.per_user_stars = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1411605001);
        int flag = TLObject.setFlag(this.flags, 1, this.isDefault);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.users);
        outputSerializedData.writeInt64(this.per_user_stars);
    }
}
