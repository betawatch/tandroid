// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class a5c extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;

    public static a5c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2044933984:
                tLObject = new m5c();
                break;
            case -1645763991:
                tLObject = new k5c();
                break;
            case -930399486:
                tLObject = new l5c();
                break;
            case -427863538:
                tLObject = new d5c();
                break;
            case -4838507:
                tLObject = new j5c();
                break;
            case 42402760:
                tLObject = new c5c();
                break;
            case 80008398:
                tLObject = new i5c();
                break;
            case 485912992:
                tLObject = new n5c();
                break;
            case 701560302:
                tLObject = new g5c();
                break;
            case 1153562857:
                tLObject = new h5c();
                break;
            case 1232373075:
                tLObject = new f5c();
                break;
            case 2044861011:
                e5c e5cVar = new e5c();
                e5cVar.emoticon = "";
                tLObject = e5cVar;
                break;
            default:
                tLObject = null;
                break;
        }
        return (a5c) TLObject.TLdeserialize("InputStickerSet", tLObject, inputSerializedData, i, z);
    }
}
