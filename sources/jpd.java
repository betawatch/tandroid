// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class jpd extends TLObject {
    public uzc set;
    public ArrayList<tzc> packs = new ArrayList<>();
    public ArrayList<szc> keywords = new ArrayList<>();
    public ArrayList<dsb> documents = new ArrayList<>();

    public static jpd a(InputSerializedData inputSerializedData, int i, boolean z) {
        jpd ppdVar;
        if (i != -1240849242) {
            ppdVar = i != -738646805 ? i != 1846886166 ? null : new npd() : new opd();
        } else {
            ppdVar = new ppd();
            ppdVar.keywords = new ArrayList<>();
        }
        return (jpd) TLObject.TLdeserialize("messages.StickerSet", ppdVar, inputSerializedData, i, z);
    }
}
