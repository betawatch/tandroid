// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ksc extends jsc {
    @Override // jsc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.name = inputSerializedData.readString(z);
        this.backdrop_id = inputSerializedData.readInt32(z);
        this.center_color = inputSerializedData.readInt32(z);
        this.edge_color = inputSerializedData.readInt32(z);
        this.pattern_color = inputSerializedData.readInt32(z);
        this.text_color = inputSerializedData.readInt32(z);
        int readInt32 = inputSerializedData.readInt32(z);
        esc escVar = new esc();
        escVar.permille = readInt32;
        this.rarity = escVar;
    }
}
