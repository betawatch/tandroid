// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ixc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int date;
    public long upgrade_stars;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftUpgradePrice";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
        this.upgrade_stars = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1712704739);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.upgrade_stars);
    }
}
