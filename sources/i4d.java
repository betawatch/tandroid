// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i4d extends TLMethod {
    private int flags;
    public boolean revoke;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        tkc tkcVar;
        if (-275956116 != i) {
            tkcVar = null;
        } else {
            tkcVar = new tkc();
            tkcVar.messages = new ArrayList<>();
        }
        return (tkc) TLObject.TLdeserialize("messages.affectedFoundMessages", tkcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.deletePhoneCallHistory";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-104078327);
        int flag = TLObject.setFlag(this.flags, 1, this.revoke);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
