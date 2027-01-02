// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hfb extends TLObject {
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
