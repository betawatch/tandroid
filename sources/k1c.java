// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class k1c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int color;
    public String name;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "attachMenuBotIconColor";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.name = inputSerializedData.readString(z);
        this.color = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1165423600);
        outputSerializedData.writeString(this.name);
        outputSerializedData.writeInt32(this.color);
    }
}
