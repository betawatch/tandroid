// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class k8c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public dsb glyphs;
    public dsb index;
    public dsb style;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "mapIndex";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.index = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.style = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.glyphs = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1567563288);
        this.index.serializeToStream(outputSerializedData);
        this.style.serializeToStream(outputSerializedData);
        this.glyphs.serializeToStream(outputSerializedData);
    }
}
