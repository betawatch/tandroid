// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ovc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int backdrop_id;
    public int center_color;
    public int edge_color;
    public String name;
    public int pattern_color;
    public int text_color;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "shareThemeBackdropOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.backdrop_id = inputSerializedData.readInt32(z);
        this.name = inputSerializedData.readString(z);
        this.center_color = inputSerializedData.readInt32(z);
        this.edge_color = inputSerializedData.readInt32(z);
        this.pattern_color = inputSerializedData.readInt32(z);
        this.text_color = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1170331218);
        outputSerializedData.writeInt32(this.backdrop_id);
        outputSerializedData.writeString(this.name);
        outputSerializedData.writeInt32(this.center_color);
        outputSerializedData.writeInt32(this.edge_color);
        outputSerializedData.writeInt32(this.pattern_color);
        outputSerializedData.writeInt32(this.text_color);
    }
}
