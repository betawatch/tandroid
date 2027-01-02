// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kvd extends TLObject {
    public ArrayList<x1d> requests;
    public y1d session;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.tonConnectPending";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.session = y1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.requests = Vector.deserialize(inputSerializedData, new isd((byte) 21), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2050952924);
        this.session.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.requests);
    }
}
