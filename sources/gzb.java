// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gzb extends ezb {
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
