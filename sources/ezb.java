// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ezb extends czb {
    public TL_stars.StarGift gift;
    public ArrayList<avc> theme_settings;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatThemeUniqueGift";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.theme_settings = Vector.deserialize(inputSerializedData, new nfe((byte) 28), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(878246344);
        this.gift.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.theme_settings);
    }
}
