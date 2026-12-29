// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class osc extends nsc {
    @Override // nsc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            long readInt64 = inputSerializedData.readInt64(z);
            llc llcVar = new llc();
            llcVar.user_id = readInt64;
            this.sender_id = llcVar;
        }
        long readInt642 = inputSerializedData.readInt64(z);
        llc llcVar2 = new llc();
        llcVar2.user_id = readInt642;
        this.recipient_id = llcVar2;
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
