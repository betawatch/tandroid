// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qrd extends TLObject {
    public ArrayList<ixc> next_prices;
    public ArrayList<ixc> prices;
    public ArrayList<ewc> sample_attributes;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftUpgradePreview";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sample_attributes = Vector.deserialize(inputSerializedData, new tbc((byte) 23), z);
        byte b = 25;
        this.prices = Vector.deserialize(inputSerializedData, new kmd(b), z);
        this.next_prices = Vector.deserialize(inputSerializedData, new kmd(b), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1038213101);
        Vector.serialize(outputSerializedData, this.sample_attributes);
        Vector.serialize(outputSerializedData, this.prices);
        Vector.serialize(outputSerializedData, this.next_prices);
    }
}
