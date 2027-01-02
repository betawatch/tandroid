// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class sgb extends TLObject {
    public ArrayList<wcc> entities = new ArrayList<>();
    public dwb geo;
    public boolean invert_media;
    public String message;
    public boolean no_webpage;
    public rqc reply_markup;
    public String title;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [ahb, sgb] */
    public static sgb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject chbVar;
        wgb wgbVar;
        switch (i) {
            case -2137335386:
                chbVar = new chb();
                break;
            case -1970903652:
                chbVar = new ahb();
                break;
            case -1937807902:
                chbVar = new ehb();
                break;
            case -1222451611:
                chbVar = new ygb((byte) 0);
                break;
            case -1163823052:
                chbVar = new fhb();
                break;
            case 85477117:
                chbVar = new xgb();
                break;
            case 174161531:
                chbVar = new dhb();
                break;
            case 175419739:
                chbVar = new ugb();
                break;
            case 416402882:
                chbVar = new vgb();
                break;
            case 894081801:
                chbVar = new zgb();
                break;
            case 904770772:
                wgb wgbVar2 = new wgb();
                wgbVar2.vcard = "";
                wgbVar = wgbVar2;
                chbVar = wgbVar;
                break;
            case 982505656:
                chbVar = new ygb((byte) 1);
                break;
            case 1130767150:
                ?? bhbVar = new bhb();
                bhbVar.venue_type = "";
                wgbVar = bhbVar;
                chbVar = wgbVar;
                break;
            case 1984755728:
                chbVar = new tgb();
                break;
            default:
                chbVar = null;
                break;
        }
        return (sgb) TLObject.TLdeserialize("BotInlineMessage", chbVar, inputSerializedData, i, z);
    }
}
