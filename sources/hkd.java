// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hkd extends TLObject {
    public static hkd a(InputSerializedData inputSerializedData, int i, boolean z) {
        hkd hkdVar;
        if (i != 16313608) {
            hkdVar = i != 732034510 ? null : new jkd();
        } else {
            ikd ikdVar = new ikd();
            ikdVar.colors = new ArrayList<>();
            hkdVar = ikdVar;
        }
        return (hkd) TLObject.TLdeserialize("help.PeerColors", hkdVar, inputSerializedData, i, z);
    }
}
