// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gie extends TLMethod {
    public long hash;
    public r2c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1977011469) {
            tLObject = i != -1598402793 ? null : new hrd();
        } else {
            grd grdVar = new grd();
            grdVar.collections = new ArrayList<>();
            tLObject = grdVar;
        }
        return (frd) TLObject.TLdeserialize("payments.StarGiftCollections", tLObject, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.getStarGiftCollections";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1743023651);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }
}
