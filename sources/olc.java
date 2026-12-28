// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class olc extends TLObject {
    public static olc a(InputSerializedData inputSerializedData, int i, boolean z) {
        olc olcVar;
        if (i == -1917633461) {
            olcVar = new rlc();
        } else if (i != -253435722) {
            olcVar = i != 1862904881 ? null : new plc();
        } else {
            qlc qlcVar = new qlc();
            qlcVar.options = new ArrayList<>();
            olcVar = qlcVar;
        }
        return (olc) TLObject.TLdeserialize("ReportResult", olcVar, inputSerializedData, i, z);
    }
}
