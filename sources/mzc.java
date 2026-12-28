// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class mzc extends TLObject {
    public static mzc a(InputSerializedData inputSerializedData, int i, boolean z) {
        mzc mzcVar;
        if (i == -1445536993) {
            mzcVar = new ozc();
        } else if (i != -1110810265) {
            mzcVar = i != 1648005024 ? null : new nzc();
        } else {
            pzc pzcVar = new pzc();
            pzcVar.match_codes = new ArrayList<>();
            mzcVar = pzcVar;
        }
        return (mzc) TLObject.TLdeserialize("UrlAuthResult", mzcVar, inputSerializedData, i, z);
    }
}
