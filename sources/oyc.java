// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class oyc extends TLObject {
    public ylc peer;

    public static oyc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject wycVar;
        switch (i) {
            case -1779253276:
                wycVar = new wyc();
                break;
            case -1269320843:
                wycVar = new syc();
                break;
            case -670195363:
                wycVar = new pyc();
                break;
            case -382740222:
                wycVar = new tyc();
                break;
            case -110658899:
                wycVar = new qyc();
                break;
            case 621656824:
                wycVar = new vyc();
                break;
            case 1617438738:
                wycVar = new ryc();
                break;
            case 2069236235:
                wycVar = new uyc();
                break;
            default:
                wycVar = null;
                break;
        }
        return (oyc) TLObject.TLdeserialize("StarsTransactionPeer", wycVar, inputSerializedData, i, z);
    }
}
