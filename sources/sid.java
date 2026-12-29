// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sid extends TLObject {
    public ArrayList<btc> next_prices;
    public ArrayList<btc> prices;
    public ArrayList<xrc> sample_attributes;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftUpgradePreview";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sample_attributes = Vector.deserialize(inputSerializedData, new rfe((byte) 12), z);
        byte b = 18;
        this.prices = Vector.deserialize(inputSerializedData, new bgd(b), z);
        this.next_prices = Vector.deserialize(inputSerializedData, new bgd(b), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1038213101);
        Vector.serialize(outputSerializedData, this.sample_attributes);
        Vector.serialize(outputSerializedData, this.prices);
        Vector.serialize(outputSerializedData, this.next_prices);
    }
}
