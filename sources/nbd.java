// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class nbd extends TLObject {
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

    public static nbd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject pbdVar;
        switch (i) {
            case -1590738760:
                pbdVar = new pbd((byte) 0);
                break;
            case 84438264:
                pbdVar = new pbd((byte) 1);
                break;
            case 499236004:
                pbdVar = new pbd((byte) 2);
                break;
            case 925826256:
                pbdVar = new obd();
                break;
            default:
                pbdVar = null;
                break;
        }
        return (nbd) TLObject.TLdeserialize("WallPaperSettings", pbdVar, inputSerializedData, i, z);
    }
}
