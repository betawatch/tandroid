// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t6e extends TLMethod {
    public int hash;
    public String lang_code;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2016381538) {
            tLObject = i != -1815339214 ? null : new pjd();
        } else {
            ojd ojdVar = new ojd();
            ojdVar.countries = new ArrayList<>();
            tLObject = ojdVar;
        }
        return (njd) TLObject.TLdeserialize("help.CountriesList", tLObject, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.getCountriesList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1935116200);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.hash);
    }
}
