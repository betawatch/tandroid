// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class bxb extends TLObject {
    public static bxb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject hxbVar;
        switch (i) {
            case -1820901387:
                hxbVar = new hxb();
                break;
            case -1721647948:
                hxbVar = new mxb();
                break;
            case -1539808867:
                hxbVar = new fxb();
                break;
            case -1273154958:
                hxbVar = new exb();
                break;
            case -1076875870:
                hxbVar = new jxb();
                break;
            case -324732716:
                hxbVar = new ixb();
                break;
            case 693484600:
                hxbVar = new dxb();
                break;
            case 1003140532:
                hxbVar = new lxb();
                break;
            case 1067663311:
                hxbVar = new kxb();
                break;
            case 1220204453:
                hxbVar = new cxb();
                break;
            case 1408487002:
                hxbVar = new nxb();
                break;
            case 1557360797:
                hxbVar = new gxb();
                break;
            default:
                hxbVar = null;
                break;
        }
        return (bxb) TLObject.TLdeserialize("InlineButtonType", hxbVar, inputSerializedData, i, z);
    }
}
