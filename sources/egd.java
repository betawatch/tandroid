// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class egd extends TLObject {
    public static egd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (egd) TLObject.TLdeserialize("aicompose.Tones", i != -1040948989 ? i != 1822232318 ? null : new fgd() : new ggd(), inputSerializedData, i, z);
    }
}
