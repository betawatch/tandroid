// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class r9c extends TLObject {
    public s9c coordinates;
    public boolean dark;
    public boolean flipped;
    public qqc reaction;

    public static r9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject w9cVar;
        switch (i) {
            case -1300094593:
                w9cVar = new w9c();
                break;
            case -1098720356:
                w9cVar = new dac();
                break;
            case -891992787:
                w9cVar = new y9c();
                break;
            case -544523486:
                w9cVar = new z9c();
                break;
            case 340088945:
                w9cVar = new bac();
                break;
            case 577893055:
                w9cVar = new v9c();
                break;
            case 926421125:
                w9cVar = new cac();
                break;
            case 1235637404:
                w9cVar = new eac();
                break;
            case 1468491885:
                w9cVar = new aac();
                break;
            case 1996756655:
                w9cVar = new x9c();
                break;
            default:
                w9cVar = null;
                break;
        }
        return (r9c) TLObject.TLdeserialize("MediaArea", w9cVar, inputSerializedData, i, z);
    }
}
