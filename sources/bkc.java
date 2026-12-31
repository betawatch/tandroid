// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class bkc extends wjc {
    public urc author;
    public int published_date;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockAuthorDate";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.author = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.published_date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1162877472);
        this.author.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.published_date);
    }
}
