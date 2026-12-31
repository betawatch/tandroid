// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bbe extends TLMethod {
    public ArrayList<Integer> id;
    public boolean increment;
    public h4c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ond ondVar;
        if (-1228606141 != i) {
            ondVar = null;
        } else {
            ondVar = new ond();
            ondVar.views = new ArrayList<>();
            ondVar.chats = new ArrayList<>();
            ondVar.users = new ArrayList<>();
        }
        return (ond) TLObject.TLdeserialize("messages.messageViews", ondVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getMessagesViews";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1468322785);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
        outputSerializedData.writeBool(this.increment);
    }
}
