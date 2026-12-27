// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fic extends eic {
    public long hash;
    public ArrayList<TL_agent.agentProvider> providers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "agent.providers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.providers = Vector.deserialize(inputSerializedData, new b1c((byte) 21), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2027776014);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.providers);
    }
}
