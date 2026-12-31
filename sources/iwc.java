// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iwc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public jwc attribute;
    public int count;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAttributeCounter";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.attribute = (jwc) TLObject.TLdeserialize("StarGiftAttributeId", readInt32 != 520210263 ? readInt32 != 1219145276 ? readInt32 != 1242965043 ? null : new mwc() : new lwc() : new kwc(), inputSerializedData, readInt32, z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(783398488);
        this.attribute.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
    }
}
