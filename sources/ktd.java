// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ktd extends TLObject {
    public ArrayList<s8d> users;
    public ArrayList<x0d> views;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.storyViews";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.views = Vector.deserialize(inputSerializedData, new ctd((byte) 3), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-560009955);
        Vector.serialize(outputSerializedData, this.views);
        Vector.serialize(outputSerializedData, this.users);
    }
}
