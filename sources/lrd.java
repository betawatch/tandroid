// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lrd extends TLObject {
    public ArrayList<lxc> next_prices;
    public ArrayList<lxc> prices;
    public ArrayList<hwc> sample_attributes;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftUpgradePreview";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sample_attributes = Vector.deserialize(inputSerializedData, new une((byte) 18), z);
        byte b = 14;
        this.prices = Vector.deserialize(inputSerializedData, new ppd(b), z);
        this.next_prices = Vector.deserialize(inputSerializedData, new ppd(b), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1038213101);
        Vector.serialize(outputSerializedData, this.sample_attributes);
        Vector.serialize(outputSerializedData, this.prices);
        Vector.serialize(outputSerializedData, this.next_prices);
    }
}
