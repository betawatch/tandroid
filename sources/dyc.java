// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dyc extends TLObject {
    public long current_level_stars;
    private int flags;
    public int level;
    public long next_level_stars;
    public long stars;

    public static dyc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (dyc) TLObject.TLdeserialize("starsRating", 453922567 != i ? null : new dyc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starsRating";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.level = inputSerializedData.readInt32(z);
        this.current_level_stars = inputSerializedData.readInt64(z);
        this.stars = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_level_stars = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(453922567);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.level);
        outputSerializedData.writeInt64(this.current_level_stars);
        outputSerializedData.writeInt64(this.stars);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.next_level_stars);
        }
    }
}
