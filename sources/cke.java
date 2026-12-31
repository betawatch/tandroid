// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cke extends TLMethod {
    public c2c call;
    public int limit;
    public String offset;
    public ArrayList<h4c> ids = new ArrayList<>();
    public ArrayList<Integer> sources = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        gsd gsdVar;
        if (-193506890 != i) {
            gsdVar = null;
        } else {
            gsdVar = new gsd();
            gsdVar.participants = new ArrayList<>();
            gsdVar.chats = new ArrayList<>();
            gsdVar.users = new ArrayList<>();
        }
        return (gsd) TLObject.TLdeserialize("phone.groupParticipants", gsdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.getGroupParticipants";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-984033109);
        this.call.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.ids);
        Vector.serializeInt(outputSerializedData, this.sources);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
