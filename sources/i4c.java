// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class i4c extends TLObject {
    public static i4c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (i4c) TLObject.TLdeserialize("InputSavedStarGift", i != -251549057 ? i != 545636920 ? i != 1764202389 ? null : new l4c() : new k4c() : new j4c(), inputSerializedData, i, z);
    }
}
