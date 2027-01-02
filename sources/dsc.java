// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dsc extends qrc {
    public qrc new_text;
    public qrc old_text;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "textDiff";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.new_text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.old_text = qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1769551024);
        this.new_text.serializeToStream(outputSerializedData);
        this.old_text.serializeToStream(outputSerializedData);
    }
}
