// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mwb extends kwb {
    public ArrayList<String> emoticons;
    public String keyword;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "emojiKeywordDeleted";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.keyword = inputSerializedData.readString(z);
        this.emoticons = Vector.deserializeString(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(594408994);
        outputSerializedData.writeString(this.keyword);
        Vector.serializeString(outputSerializedData, this.emoticons);
    }
}
