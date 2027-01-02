// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sdd extends TLObject {
    public static sdd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (sdd) TLObject.TLdeserialize("WidgetQueryType", i != -12897356 ? i != 383307531 ? i != 421545948 ? null : new vdd() : new tdd() : new udd(), inputSerializedData, i, z);
    }
}
