// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class hhd extends TLObject {
    public ArrayList<String> lang_codes;
    public ArrayList<nhb> media;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "bots.previewInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.media = Vector.deserialize(inputSerializedData, new j0d((byte) 28), z);
        this.lang_codes = Vector.deserializeString(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(212278628);
        Vector.serialize(outputSerializedData, this.media);
        Vector.serializeString(outputSerializedData, this.lang_codes);
    }
}
