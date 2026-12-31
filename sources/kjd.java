// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class kjd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static kjd a(InputSerializedData inputSerializedData, int i, boolean z) {
        mjd mjdVar;
        if (i == -1000708810) {
            mjdVar = new mjd();
        } else if (i != -860107216) {
            mjdVar = null;
        } else {
            ljd ljdVar = new ljd();
            ljdVar.entities = new ArrayList<>();
            mjdVar = ljdVar;
        }
        return (kjd) TLObject.TLdeserialize("help.AppUpdate", mjdVar, inputSerializedData, i, z);
    }
}
