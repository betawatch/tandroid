// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class kkc extends TLObject {
    public static kkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        kkc kkcVar;
        switch (i) {
            case -1955338397:
                kkcVar = new skc();
                break;
            case -1198497870:
                kkcVar = new rkc();
                break;
            case -463335103:
                kkcVar = new wkc();
                break;
            case -320241333:
                kkcVar = new qkc();
                break;
            case -156895185:
                kkcVar = new tkc();
                break;
            case -135735141:
                kkcVar = new okc();
                break;
            case -125240806:
                kkcVar = new vkc();
                break;
            case -123988:
                kkcVar = new pkc();
                break;
            case 558242653:
                kkcVar = new mkc();
                break;
            case 1103656293:
                ukc ukcVar = new ukc();
                ukcVar.chats = new ArrayList<>();
                kkcVar = ukcVar;
                break;
            case 1698855810:
                kkcVar = new lkc();
                break;
            case 1796427406:
                nkc nkcVar = new nkc();
                nkcVar.chats = new ArrayList<>();
                kkcVar = nkcVar;
                break;
            default:
                kkcVar = null;
                break;
        }
        return (kkc) TLObject.TLdeserialize("PrivacyRule", kkcVar, inputSerializedData, i, z);
    }
}
