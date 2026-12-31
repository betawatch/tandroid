// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ftb extends dtb {
    public fwc gift;
    public ArrayList<d1d> theme_settings;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatThemeUniqueGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.theme_settings = Vector.deserialize(inputSerializedData, new nkb((byte) 7), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(878246344);
        this.gift.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.theme_settings);
    }
}
