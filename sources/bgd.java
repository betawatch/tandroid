// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class bgd extends TLObject {
    public ArrayList<s8d> users = new ArrayList<>();

    public static bgd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (bgd) TLObject.TLdeserialize("aicompose.Tones", i != -1040948989 ? i != 1822232318 ? null : new cgd() : new dgd(), inputSerializedData, i, z);
    }
}
