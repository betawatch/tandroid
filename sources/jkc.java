// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jkc extends ikc {
    public ArrayList<Integer> bg_colors;
    public ArrayList<Integer> palette_colors;
    public ArrayList<Integer> story_colors;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.peerColorProfileSet";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.palette_colors = Vector.deserializeInt(inputSerializedData, z);
        this.bg_colors = Vector.deserializeInt(inputSerializedData, z);
        this.story_colors = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1987928555);
        Vector.serializeInt(outputSerializedData, this.palette_colors);
        Vector.serializeInt(outputSerializedData, this.bg_colors);
        Vector.serializeInt(outputSerializedData, this.story_colors);
    }
}
