// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class n4d extends TLObject {
    public int background_color;
    public boolean blur;
    public String emoticon;
    public int flags;
    public int fourth_background_color;
    public int intensity;
    public boolean motion;
    public int rotation;
    public int second_background_color;
    public int third_background_color;

    public static n4d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject p4dVar;
        switch (i) {
            case -1590738760:
                p4dVar = new p4d((byte) 0);
                break;
            case 84438264:
                p4dVar = new p4d((byte) 1);
                break;
            case 499236004:
                p4dVar = new p4d((byte) 2);
                break;
            case 925826256:
                p4dVar = new o4d();
                break;
            default:
                p4dVar = null;
                break;
        }
        return (n4d) TLObject.TLdeserialize("WallPaperSettings", p4dVar, inputSerializedData, i, z);
    }
}
