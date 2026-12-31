// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nlc extends wjc {
    public ArrayList<jmc> articles;
    public urc title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockRelatedArticles";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.articles = Vector.deserialize(inputSerializedData, new zgc((byte) 4), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(370236054);
        this.title.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.articles);
    }
}
