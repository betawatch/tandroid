// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e2c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String semantics;
    public ArrayList<Integer> sources = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "groupCallParticipantVideoSourceGroup";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.semantics = inputSerializedData.readString(z);
        this.sources = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-592373577);
        outputSerializedData.writeString(this.semantics);
        Vector.serializeInt(outputSerializedData, this.sources);
    }
}
