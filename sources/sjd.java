// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sjd extends rjd {
    public ArrayList<ujd> countries;
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.countriesList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.countries = Vector.deserialize(inputSerializedData, new lhd((byte) 15), z);
        this.hash = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2016381538);
        Vector.serialize(outputSerializedData, this.countries);
        outputSerializedData.writeInt32(this.hash);
    }
}
