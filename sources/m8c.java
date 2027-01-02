// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class m8c extends TLObject {
    public n8c coordinates;
    public boolean dark;
    public boolean flipped;
    public zpc reaction;

    public static m8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject r8cVar;
        switch (i) {
            case -1300094593:
                r8cVar = new r8c();
                break;
            case -1098720356:
                r8cVar = new y8c();
                break;
            case -891992787:
                r8cVar = new t8c();
                break;
            case -544523486:
                r8cVar = new u8c();
                break;
            case 340088945:
                r8cVar = new w8c();
                break;
            case 577893055:
                r8cVar = new q8c();
                break;
            case 926421125:
                r8cVar = new x8c();
                break;
            case 1235637404:
                r8cVar = new z8c();
                break;
            case 1468491885:
                r8cVar = new v8c();
                break;
            case 1996756655:
                r8cVar = new s8c();
                break;
            default:
                r8cVar = null;
                break;
        }
        return (m8c) TLObject.TLdeserialize("MediaArea", r8cVar, inputSerializedData, i, z);
    }
}
