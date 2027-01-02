// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class muc extends TLObject {
    public static muc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject wucVar;
        switch (i) {
            case -1997373508:
                wucVar = new wuc();
                break;
            case -1884362354:
                wucVar = new fvc();
                break;
            case -1845219337:
                wucVar = new lvc();
                break;
            case -1727382502:
                wucVar = new hvc();
                break;
            case -1584933265:
                wucVar = new xuc();
                break;
            case -1441998364:
                wucVar = new evc();
                break;
            case -1336228175:
                wucVar = new puc();
                break;
            case -1234857938:
                wucVar = new ruc();
                break;
            case -1150187996:
                wucVar = new jvc();
                break;
            case -774682074:
                wucVar = new gvc();
                break;
            case -718310409:
                wucVar = new vuc();
                break;
            case -651419003:
                wucVar = new mvc();
                break;
            case -606432698:
                wucVar = new uuc();
                break;
            case -580219064:
                wucVar = new suc();
                break;
            case -424899985:
                wucVar = new dvc();
                break;
            case -378127636:
                wucVar = new kvc();
                break;
            case -212740181:
                wucVar = new cvc();
                break;
            case -67566928:
                wucVar = new zuc();
                break;
            case -44119819:
                wucVar = new nuc();
                break;
            case 381645902:
                wucVar = new bvc();
                break;
            case 393186209:
                wucVar = new tuc();
                break;
            case 608050278:
                wucVar = new ivc();
                break;
            case 630664139:
                wucVar = new quc();
                break;
            case 909162586:
                wucVar = new avc();
                break;
            case 1381386387:
                wucVar = new yuc();
                break;
            case 1653390447:
                wucVar = new ouc();
                break;
            default:
                wucVar = null;
                break;
        }
        return (muc) TLObject.TLdeserialize("SendMessageAction", wucVar, inputSerializedData, i, z);
    }
}
