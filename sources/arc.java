// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class arc extends TLObject {
    public static arc a(InputSerializedData inputSerializedData, int i, boolean z) {
        arc arcVar;
        if (i == -1917633461) {
            arcVar = new drc();
        } else if (i != -253435722) {
            arcVar = i != 1862904881 ? null : new brc();
        } else {
            crc crcVar = new crc();
            crcVar.options = new ArrayList<>();
            arcVar = crcVar;
        }
        return (arc) TLObject.TLdeserialize("ReportResult", arcVar, inputSerializedData, i, z);
    }
}
