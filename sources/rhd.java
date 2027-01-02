// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rhd extends phd {
    public ArrayList<awc> options;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channels.sponsoredMessageReportResultChooseOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.options = Vector.deserialize(inputSerializedData, new lhd((byte) 2), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2073059774);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.options);
    }
}
