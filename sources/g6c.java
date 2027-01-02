// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class g6c extends TLObject {
    public long access_hash;
    public long user_id;

    public static g6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject i6cVar;
        switch (i) {
            case -1182234929:
                i6cVar = new i6c();
                break;
            case -668391402:
                i6cVar = new m6c();
                break;
            case -233744186:
                i6cVar = new h6c();
                break;
            case -138301121:
                i6cVar = new l6c();
                break;
            case 497305826:
                i6cVar = new j6c();
                break;
            case 756118935:
                i6cVar = new k6c();
                break;
            default:
                i6cVar = null;
                break;
        }
        return (g6c) TLObject.TLdeserialize("InputUser", i6cVar, inputSerializedData, i, z);
    }
}
