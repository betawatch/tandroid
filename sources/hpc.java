// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hpc extends TLObject {
    public static hpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1955338397:
                tLObject = new ppc();
                break;
            case -1198497870:
                tLObject = new opc();
                break;
            case -463335103:
                tLObject = new tpc();
                break;
            case -320241333:
                tLObject = new npc();
                break;
            case -156895185:
                tLObject = new qpc();
                break;
            case -135735141:
                tLObject = new lpc();
                break;
            case -125240806:
                tLObject = new spc();
                break;
            case -123988:
                tLObject = new mpc();
                break;
            case 558242653:
                tLObject = new jpc();
                break;
            case 1103656293:
                rpc rpcVar = new rpc();
                rpcVar.chats = new ArrayList<>();
                tLObject = rpcVar;
                break;
            case 1698855810:
                tLObject = new ipc();
                break;
            case 1796427406:
                kpc kpcVar = new kpc();
                kpcVar.chats = new ArrayList<>();
                tLObject = kpcVar;
                break;
            default:
                tLObject = null;
                break;
        }
        return (hpc) TLObject.TLdeserialize("PrivacyRule", tLObject, inputSerializedData, i, z);
    }
}
