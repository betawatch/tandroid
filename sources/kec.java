// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kec extends jec {
    @Override // jec, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.users = VectorLegacy.deserialize_IntAsLong(inputSerializedData, z);
    }
}
