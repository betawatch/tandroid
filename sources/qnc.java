// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class qnc extends TLObject {
    public byte[] bytes;
    public int gradientBottomColor;
    public int gradientTopColor;
    public int h;
    public TLRPC.FileLocation location;
    public int size;
    public String type;
    public int w;

    public static qnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tncVar;
        switch (i) {
            case -668906175:
                tncVar = new tnc();
                break;
            case -525288402:
                tncVar = new znc();
                break;
            case -374917894:
                tncVar = new snc();
                break;
            case -96535659:
                tncVar = new wnc();
                break;
            case 35527382:
                tncVar = new rnc();
                break;
            case 236446268:
                tncVar = new vnc();
                break;
            case 1520986705:
                tncVar = new xnc();
                break;
            case 1976012384:
                tncVar = new unc();
                break;
            case 2009052699:
                tncVar = new ync();
                break;
            default:
                tncVar = null;
                break;
        }
        qnc qncVar = (qnc) TLObject.TLdeserialize("PhotoSize", tncVar, inputSerializedData, i, z);
        if (qncVar != null && qncVar.location == null) {
            qncVar.location = new TLRPC.TL_fileLocationUnavailable();
        }
        return qncVar;
    }
}
