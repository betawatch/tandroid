// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rgc extends qgc {
    @Override // qgc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.wallpaper = m4d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
