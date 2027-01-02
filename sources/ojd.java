// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ojd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static ojd a(InputSerializedData inputSerializedData, int i, boolean z) {
        qjd qjdVar;
        if (i == -1000708810) {
            qjdVar = new qjd();
        } else if (i != -860107216) {
            qjdVar = null;
        } else {
            pjd pjdVar = new pjd();
            pjdVar.entities = new ArrayList<>();
            qjdVar = pjdVar;
        }
        return (ojd) TLObject.TLdeserialize("help.AppUpdate", qjdVar, inputSerializedData, i, z);
    }
}
