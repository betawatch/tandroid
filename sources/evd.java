// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class evd extends TLObject {
    public ArrayList<Integer> dcs;
    public String token;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.secretPhraseParts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.token = inputSerializedData.readString(z);
        this.dcs = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-422514943);
        outputSerializedData.writeString(this.token);
        Vector.serializeInt(outputSerializedData, this.dcs);
    }
}
