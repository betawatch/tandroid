// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fwc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public gwc attribute;
    public int count;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAttributeCounter";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.attribute = (gwc) TLObject.TLdeserialize("StarGiftAttributeId", readInt32 != 520210263 ? readInt32 != 1219145276 ? readInt32 != 1242965043 ? null : new jwc() : new iwc() : new hwc(), inputSerializedData, readInt32, z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(783398488);
        this.attribute.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
    }
}
