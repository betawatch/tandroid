// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lbd extends kbd {
    public ArrayList<nbd> countries;
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.countriesList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.countries = Vector.deserialize(inputSerializedData, new u9d((byte) 11), z);
        this.hash = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2016381538);
        Vector.serialize(outputSerializedData, this.countries);
        outputSerializedData.writeInt32(this.hash);
    }
}
